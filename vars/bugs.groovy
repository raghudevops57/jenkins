def check_bugs(String COMPONENT) {
  sh "sonar-scanner -Dsonar.projectKey=${COMPONENT} -Dsonar.sources=. -Dsonar.host.url=http://172.31.14.43:9000 -Dsonar.login=a31cadb370c8d8a852efa17af11b87cd1aef67bb"
  sh "sonar-quality-gate.sh admin admin123 172.31.14.43 ${COMPONENT}"
}
