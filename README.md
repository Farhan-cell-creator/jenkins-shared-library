# Jenkins Shared Library

## Vars

- notifySlack(message) → Sends Slack message
- buildAndPushImage(name, tag) → Docker build + push
- runSonarScan(projectKey) → Runs SonarQube scan

## Classes

### NotificationService
- sendSlack(message)

### DockerHelper
- buildImage(name, tag)
- pushImage(name, tag)