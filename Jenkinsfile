pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.10.3'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out Parking Fee Calculator source code'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building Maven project and running JUnit tests'
                bat 'mvn clean verify'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Running SonarQube code analysis'

                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar'
                }
            }
        }
    }

    post {
        success {
            echo 'Parking project build and SonarQube analysis completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Please check the Jenkins console output.'
        }
    }
}
