
def call() {
    echo "Waiting for SonarQube Quality Gate..."

    timeout(time: 5, unit: 'MINUTES') {
        def qualityGate = waitForQualityGate()

        if (qualityGate.status != 'OK') {
            error "SonarQube Quality Gate failed: ${qualityGate.status}"
        }
    }

    echo "SonarQube Quality Gate Passed!"
}
