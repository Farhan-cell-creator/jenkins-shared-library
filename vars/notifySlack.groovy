def call(Map config) {

    if (!config.message) {
        error "message is required"
    }

    sh """
    curl -X POST -H 'Content-type: application/json' \
    --data '{"text":"${config.message}"}' ${env.SLACK_WEBHOOK}
    """
}