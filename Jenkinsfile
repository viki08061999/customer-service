
pipeline {

    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Customer Service code checkout completed'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package'
            }
        }
        
        stage('Deploy to D Drive') {
		    steps {
		        bat '''
		            powershell -NoProfile -ExecutionPolicy Bypass -File deploy.ps1 -JarPath "target\\customer-service-0.0.1-SNAPSHOT.jar" -Port 8081
		        '''
		    }
		}
    }

    post {
        success {
            echo 'Build Successful!'
        }

        failure {
            echo 'Build Failed!'
        }
    }
}
}
 (Added D drive deployment configuration)
