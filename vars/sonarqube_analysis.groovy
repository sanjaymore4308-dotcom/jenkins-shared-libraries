def call(String installationName, String projectKey, String projectName) {

    echo "Starting SonarQube Analysis..."

    withSonarQubeEnv('sonar-qube') {
        sh """
            /opt/sonar-scanner/bin/sonar-scanner \
            -Dsonar.projectKey=${projectKey} \
            -Dsonar.projectName=${projectName} \
            -Dsonar.sources=. \
            -Dsonar.host.url=\$SONAR_HOST_URL
        """
    }

    echo "SonarQube Analysis Completed."
}


    echo "SonarQube Analysis Completed."
}
