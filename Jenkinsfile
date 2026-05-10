pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
        jdk   'JDK-11'
    }

    parameters {
        choice(
            name: 'BROWSER',
            choices: ['chrome', 'firefox'],
            description: 'Browser to run tests on'
        )
        choice(
            name: 'TAG',
            choices: ['@smoke', '@regression', '@search', '@product'],
            description: 'Cucumber tag to filter test scenarios'
        )
        booleanParam(
            name: 'HEADLESS',
            defaultValue: true,
            description: 'Run browser in headless mode (required for CI)'
        )
    }

    environment {
        REPORT_DIR      = 'reports'
        TIMESTAMP       = sh(script: "date '+%Y%m%d_%H%M%S'", returnStdout: true).trim()
        BUILD_LABEL     = "Build-${env.BUILD_NUMBER}-${TIMESTAMP}"
    }

    options {
        // Keep last 10 builds to avoid filling up disk
        buildDiscarder(logRotator(numToKeepStr: '10'))
        // Fail the build if it runs longer than 30 minutes
        timeout(time: 30, unit: 'MINUTES')
        // Prevent concurrent builds on the same branch
        disableConcurrentBuilds()
        timestamps()
    }

    stages {

        stage('Checkout') {
            steps {
                echo "Checking out source code for ${BUILD_LABEL}"
                checkout scm
            }
        }

        stage('Validate & Compile') {
            steps {
                echo 'Validating POM and compiling test sources...'
                sh 'mvn clean compile test-compile -q'
            }
        }

        stage('Run Tests') {
            steps {
                echo "Running tag=${params.TAG} on browser=${params.BROWSER} (headless=${params.HEADLESS})"
                sh """
                    mvn test \
                        -Dbrowser=${params.BROWSER} \
                        -Dheadless=${params.HEADLESS} \
                        -Dcucumber.filter.tags="${params.TAG}" \
                        -Dsurefire.failIfNoSpecifiedTests=false
                """
            }
            post {
                always {
                    // Stash reports so the Publish stage always has them
                    stash includes: 'reports/**', name: 'test-reports', allowEmpty: true
                }
            }
        }

        stage('Publish Reports') {
            steps {
                unstash 'test-reports'

                // Cucumber HTML report plugin
                cucumber(
                    fileIncludePattern: 'reports/*.json',
                    jsonReportDirectory: 'reports',
                    reportTitle: "Amazon Automation — ${BUILD_LABEL}",
                    buildStatus: 'UNSTABLE'
                )

                // Archive raw artifacts (screenshots + HTML)
                archiveArtifacts(
                    artifacts: 'reports/**/*',
                    allowEmptyArchive: true,
                    fingerprint: true
                )
            }
        }
    }

    post {
        success {
            echo "All tests passed for ${BUILD_LABEL}"
        }
        unstable {
            echo "Some tests failed — build marked UNSTABLE. Check the Cucumber report."
        }
        failure {
            echo "Build failed at pipeline level (compile error or infrastructure issue)."
        }
        always {
            // Clean workspace to avoid stale files affecting the next run
            cleanWs()
        }
    }
}
