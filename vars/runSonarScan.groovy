def call(Map config) {

    sh """
    sonar-scanner \
    -Dsonar.projectKey=${config.projectKey} \
    -Dsonar.sources=.
    """
}