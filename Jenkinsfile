pipeline {
    agent any
    stages {
        stage('Checkout') { steps { checkout scm } }
        stage('Run tests') { steps { sh 'mvn clean test -Dbrowser=chrome -Dheadless=true' } }
    }
    post {
        always {
            archiveArtifacts artifacts: 'target/surefire-reports/**,screenshots/**', allowEmptyArchive: true
        }
    }
}
