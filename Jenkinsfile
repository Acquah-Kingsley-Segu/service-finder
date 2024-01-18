@Library("shared-libraries") _

def appName="service-provider-finder"
def deployGroup="testing"
def bucketName="incident-management-media-dev"
def s3FileName="service-provider-finder-REVISION"

pipeline {
    agent any
    stages {
        stage('Prepare to Deploy') {
            when {
                branch 'testing'
            }
            steps {
                prepareToDeploy(s3FileName: s3FileName, appName: appName, bucketName: bucketName)
            }
        }

        stage('Deploy to Testing') {
            when {
                branch 'testing'
            }
            steps {
                createDeployment(appName: appName, deploymentGroupName: deployGroup, bucketName: bucketName, s3FileName: s3FileName)
            }
        }
    }

    post {
        always {
            cleanWs()
        }
    }
}
