package org.yourteam

class DockerHelper {

    def script

    DockerHelper(script) {
        this.script = script
    }

    def buildImage(name, tag) {
        script.sh "docker build -t ${name}:${tag} ."
    }

    def pushImage(name, tag) {
        script.sh "docker push ${name}:${tag}"
    }
}