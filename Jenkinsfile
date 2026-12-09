pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        timestamps()
        disableConcurrentBuilds()
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Downloading source code'
                checkout scm
            }
        }

        stage('Verify Environment') {
            steps {
                bat 'java -version'
                bat 'mvn --version'
                bat 'git --version'
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling application'
                bat 'mvn clean compile'
            }
        }

        stage('Unit Testing') {
            steps {
                echo 'Executing unit tests'
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Generating JAR artifact'
                bat 'mvn package -DskipTests'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: true
        }

        success {
            echo 'CI Pipeline completed successfully!'
        }

        failure {
            echo 'CI Pipeline failed. Check console logs.'
        }
    }
}
