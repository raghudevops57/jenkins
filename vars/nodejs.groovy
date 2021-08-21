//def call(String COMPONENT) {
//  pipeline {
//    agent any
//
//    stages {
//
//      stage('Find Bugs') {
//        steps {
//          sh "echo ${COMPONENT}"
////          script {
////            bugs.check_bugs()
////          }
//        }
//      }
//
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
//    }
//
//    post {
//      always {
//        cleanWs()
//      }
//    }
//
//  }
//}

def call(int buildNumber) {
  if (buildNumber % 2 == 0) {
    pipeline {
      agent any
      stages {
        stage('Even Stage') {
          steps {
            echo "The build number is even"
          }
        }
      }
    }
  } else {
    pipeline {
      agent any
      stages {
        stage('Odd Stage') {
          steps {
            echo "The build number is odd"
          }
        }
      }
    }
  }
}