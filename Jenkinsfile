pipeline {
    agent any

    tools {
        maven 'Maven3' // Match exact name in Manage Jenkins -> Tools
    }

    parameters {
        string(name: 'CUCUMBER_TAGS', defaultValue: '@regression', description: 'Cucumber tag expression (e.g. @regression, @place, @jira)')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Run API Automation Suite') {
            steps {
                script {
                    def mvnCmd = "mvn clean test -Dcucumber.filter.tags=\"${params.CUCUMBER_TAGS}\""
                    if (isUnix()) {
                        sh mvnCmd
                    } else {
                        bat mvnCmd
                    }
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/cucumber-reports/cucumber.xml'
            archiveArtifacts artifacts: 'target/cucumber-reports/**/*', allowEmptyArchive: true
        }
    }
}