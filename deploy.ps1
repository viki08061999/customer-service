
param(
    [string]$JarPath,
    [string]$DeployDir = "D:\deploy\customer-service",
    [int]$Port = 8081
)

$ErrorActionPreference = "Stop"

# 1. Verify JAR file
if (!(Test-Path $JarPath)) {
    throw "JAR file not found: $JarPath"
}

# 2. Create deployment directory
New-Item -ItemType Directory -Force -Path $DeployDir | Out-Null

$TargetJar = Join-Path $DeployDir "customer-service.jar"
$PidFile = Join-Path $DeployDir "app.pid"
$LogFile = Join-Path $DeployDir "app.log"
$ErrorLog = Join-Path $DeployDir "app-error.log"

# 3. Stop previous deployed application
if (Test-Path $PidFile) {
    $OldPid = [int](Get-Content $PidFile -Raw).Trim()

    $OldProcess = Get-CimInstance Win32_Process `
        -Filter "ProcessId = $OldPid" `
        -ErrorAction SilentlyContinue

    if ($OldProcess -and
        $OldProcess.CommandLine -like "*customer-service.jar*") {
        Stop-Process -Id $OldPid -Force
        Start-Sleep -Seconds 3
    }

    Remove-Item $PidFile -Force
}

# 4. Copy latest JAR
Copy-Item $JarPath $TargetJar -Force

# 5. Start application
$Process = Start-Process `
    -FilePath "java" `
    -ArgumentList "-jar `"$TargetJar`"" `
    -WorkingDirectory $DeployDir `
    -RedirectStandardOutput $LogFile `
    -RedirectStandardError $ErrorLog `
    -PassThru

$Process.Id | Set-Content $PidFile

Write-Host "Application started. PID: $($Process.Id)"

# 6. Verify application port
$Healthy = $false

for ($i = 1; $i -le 30; $i++) {
    Start-Sleep -Seconds 2
    $Process.Refresh()

    if ($Process.HasExited) {
        throw "Application stopped. Check app-error.log"
    }

    $PortCheck = Test-NetConnection `
        -ComputerName localhost `
        -Port $Port `
        -InformationLevel Quiet `
        -WarningAction SilentlyContinue

    if ($PortCheck) {
        $Healthy = $true
        break
    }
}

if (!$Healthy) {
    throw "Application did not start on port $Port. Check logs."
}

Write-Host "Deployment completed successfully!"
