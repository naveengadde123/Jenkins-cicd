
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
                echo "Building branch: ${env.BRANCH_NAME}"
                echo "Testing automatic webhook trigger"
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

        stage('Development') {
            when {
                branch 'dev'
            }
            steps {
                echo 'Development branch selected'
                echo 'Target environment: DEV'
                echo 'Target port: 8085'
            }
        }

        stage('Quality Assurance') {
            when {
                branch 'QA'
            }
            steps {
                echo 'QA branch selected'
                echo 'Target environment: QA'
                echo 'Target port: 8086'
            }
        }

        stage('User Acceptance Testing') {
            when {
                branch 'UAT'
            }
            steps {
                echo 'UAT branch selected'
                echo 'Target environment: UAT'
                echo 'Target port: 8087'
            }
        }

        stage('Production') {
            when {
                branch 'main'
            }
            steps {
                echo 'Production branch selected'
                echo 'Target environment: PROD'
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: true
        }

        success {
            echo "Pipeline successful for ${env.BRANCH_NAME}"
        }

        failure {
            echo "Pipeline failed for ${env.BRANCH_NAME}"
        }
    }
}



