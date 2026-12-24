
pipeline {

    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    stages {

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

                archiveArtifacts artifacts: 'target/*.jar',
                    fingerprint: true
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
            echo 'CI/CD pipeline completed successfully!'
            echo 'Customer Service deployment completed.'
        }

        failure {
            echo 'Pipeline failed. Please check Console Output.'
        }
    }
}
