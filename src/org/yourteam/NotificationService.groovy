package org.yourteam

class NotificationService {

    def script

    NotificationService(script) {
        this.script = script
    }

    def sendSlack(message) {
        script.sh """
        curl -X POST -H 'Content-type: application/json' \
        --data '{"text":"${message}"}' ${script.env.SLACK_WEBHOOK}
        """
    }
}