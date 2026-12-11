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
                dir('backend') {
                    echo 'Compilation du projet...'
                    sh 'mvn clean compile'
                }
            }
        }

        stage('Tests') {
            steps {
                dir('backend') {
                    echo 'Execution des tests...'
                    sh 'mvn verify'
                    sh 'test -s target/site/jacoco/jacoco.xml'
                }
            }
        }

        stage('SonarQube') {
            steps {
                dir('backend') {
                    echo 'Analyse SonarQube...'
                    withSonarQubeEnv('SonarQube') {
                        sh '''
                            mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.2.0.4988:sonar \
                            -Dsonar.projectKey=5SIM1_MEKKI_MohamedAli \
                            -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                            '''
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                dir('backend') {
                    echo 'Creation du package...'
                    sh 'mvn package -DskipTests'
                }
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
