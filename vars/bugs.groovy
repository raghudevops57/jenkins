def check_bugs() {
  sh "sonar-scanner -Dsonar.projectKey=cart -Dsonar.sources=."
}
