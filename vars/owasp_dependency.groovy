
def call() {
    echo "Starting OWASP Dependency-Check..."

    dependencyCheck(
        odcInstallation: 'OWASP',
        additionalArguments: '--scan ./ --format XML'
    )

    dependencyCheckPublisher(
        pattern: '**/dependency-check-report.xml'
    )

    echo "OWASP Dependency-Check completed."
}
