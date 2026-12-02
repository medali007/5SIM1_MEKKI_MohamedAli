
pipeline {
    agent any

    stages {

        stage('GIT') {
            steps {
                echo 'Recuperation du code source...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compilation du projet...'
                sh 'mvn clean compile'
            }
        }

        stage('Tests') {
            steps {
                echo 'Execution des tests unitaires...'
                sh 'mvn test'
            }
        }

        stage('SonarQube') {
            steps {
                echo 'Analyse de la qualite du code...'
                withSonarQubeEnv('SonarQube') {
                    sh 'mvn sonar:sonar -Dsonar.projectKey=5SIM1_MEKKI_MohamedAli'
                }
            }
        }

        stage('Quality Gate') {
            steps {
                echo 'Verification du Quality Gate...'
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Generation du livrable...'
                sh 'mvn package -DskipTests'
            }
        }
    }

    post {
        success {
            echo 'Pipeline execute avec succes !'
        }

        failure {
            echo 'Echec du pipeline !'
        }
    }
}
