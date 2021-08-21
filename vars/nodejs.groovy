def call(String COMPONENT) {
  pipeline {
    agent any

    environment {
      SQ_TOKEN = credentials("SQ_TOKEN")
    }

    stages {

      stage('Find Bugs') {
        steps {
          script {
            bugs.check_bugs(COMPONENT, SQ_TOKEN)
          }
        }
      }

//      stage('Download NodeJS Dependencies') {
//        steps {
//          sh "npm install"
//        }
//      }
//
//      stage('Test Cases') {
//        steps {
//          echo "Test Cases"
//        }
//      }
//
    }

    post {
      always {
        cleanWs()
      }
    }

  }
}