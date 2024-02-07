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
                branch 'staging'
            }
            steps {
                prepareToDeploy(s3FileName: s3FileName, appName: appName, bucketName: bucketName)
            }
        }

        stage('Deploy to Testing') {
            when {
                branch 'staging'
            }
            steps {
                withAWS(region: 'eu-west-1',credentials: 'aws-cred') {
                    script {
                        def gitSha = sh(
                            script: 'git log -n 1 --pretty=format:"%H"',
                            returnStdout: true
                        )
                        s3FileName = "${s3FileName}-${gitSha}"
                        sh """
                            aws deploy create-deployment \
                            --application-name ${appName} \
                            --deployment-config-name CodeDeployDefault.OneAtATime \
                            --deployment-group-name ${deployGroup} \
                            --file-exists-behavior OVERWRITE \
                            --s3-location bucket=${bucketName},bundleType=zip,key=${s3FileName}.zip
                        """
                    }
                }
            }
        }
    }

    post {
        always {
            cleanWs()
        }
    }
}
