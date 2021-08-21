def check_bugs(String COMPONENT, String SQ_TOKEN) {
  sh "sonar-scanner -Dsonar.projectKey=${COMPONENT} -Dsonar.sources=. -Dsonar.host.url=http://172.31.14.43:9000 -Dsonar.login=${SQ_TOKEN}"
  sh "sonar-quality-gate.sh admin admin123 172.31.14.43 ${COMPONENT}"
}
