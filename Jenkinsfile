// Pipeline CI : récupération du code -> compilation -> tests -> package
pipeline {
    agent any

    tools {
        // Noms déclarés dans Administrer Jenkins > Tools
        jdk 'JDK-17'
        maven 'MAVEN-3.9'
    }

    triggers {
        // Poll SCM : interroge le dépôt chaque minute, ne construit que s'il y a un nouveau commit
        pollSCM('* * * * *')
    }

    options {
        timeout(time: 10, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '20'))
        disableConcurrentBuilds()
    }

    stages {
        stage('Compilation') {
            steps {
                sh 'mvn -B -ntp clean compile'
            }
        }
        stage('Tests') {
            steps {
                sh 'mvn -B -ntp test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Package') {
            steps {
                // Les tests viennent d'être exécutés à l'étape précédente
                sh 'mvn -B -ntp package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }
    }

    post {
        success { echo "Build réussi pour le commit ${env.GIT_COMMIT}" }
        failure { echo "Build en échec pour le commit ${env.GIT_COMMIT} : lire la première erreur ci-dessus" }
    }
}
