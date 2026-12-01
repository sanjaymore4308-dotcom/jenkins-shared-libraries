
def call() {
    echo "Starting OWASP Dependency-Check..."

    dependencyCheck(
        odcInstallation: 'OWASP',
        nvdCredentialsId: 'NVD',
        additionalArguments: '--scan ./ --format XML --nvdApiDelay 8000'
    )

    dependencyCheckPublisher(
        pattern: '**/dependency-check-report.xml'
    )

    echo "OWASP Dependency-Check completed."
}
