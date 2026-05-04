def call(Map config) {

    if (!config.name || !config.tag) {
        error "name and tag required"
    }

    sh "docker build -t ${config.name}:${config.tag} ."
    sh "docker push ${config.name}:${config.tag}"
}