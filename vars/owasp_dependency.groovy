

def call() {
    echo "Starting OWASP Dependency-Check..."

    dependencyCheck(
        odcInstallation: 'OWASP-12.2.2',
        additionalArguments: '--scan ./ --format XML --nvdApiDelay 8000'
    )

    dependencyCheckPublisher(
        pattern: '**/dependency-check-report.xml'
    )

    echo "OWASP Dependency-Check completed."
}
