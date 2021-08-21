def check_bugs() {
  sh "sonar-scanner -Dsonar.projectKey=cart -Dsonar.sources=. -Dsonar.host.url=http://172.31.14.43:9000"
}
