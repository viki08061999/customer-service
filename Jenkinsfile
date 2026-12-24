pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Customer Service source code checked out'
            }
        }

        stage('Build') {
            steps {
                bat '.\\mvnw.cmd clean compile'
            }
        }

        stage('Test') {
            steps {
                bat '.\\mvnw.cmd test'
            }
        }

        stage('Package') {
            steps {
                bat '.\\mvnw.cmd package'
            }
        }

    }

    post {
        success {
            echo 'Customer Service Build Successful!'
        }

        failure {
            echo 'Customer Service Build Failed!'
        }
    }
}
