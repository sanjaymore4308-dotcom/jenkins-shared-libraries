def call(String url, String branch) {
    echo "Checking out source code..."
    git url: url, branch: branch
}
