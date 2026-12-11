pipeline {
    agent any

    tools {
        maven 'Maven3'      // name set in Manage Jenkins > Tools > Maven installations
    }

    parameters {
        string(name: 'RECIPIENTS',
               defaultValue: 'lalithkumarbv01@gmail.com',
               description: 'Comma-separated e-mail IDs that receive the report')
    }

    triggers {
        // Weekdays at 6:30 PM India time. Delete this block for manual runs only.
        cron('''TZ=Asia/Kolkata
30 18 * * 1-5''')
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '20'))
        timeout(time: 1, unit: 'HOURS')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Run Tests') {
            steps {
                // failure.ignore: failed tests mark the build UNSTABLE instead of stopping it,
                // so the report e-mail is always sent
                bat 'mvn -B clean test -Dheadless=true -Dmaven.test.failure.ignore=true'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'reports/**', allowEmptyArchive: true
            emailext(
                to: params.RECIPIENTS,
                subject: '${BUILD_STATUS}: ${PROJECT_NAME} - Build #${BUILD_NUMBER}',
                mimeType: 'text/html',
                attachmentsPattern: 'reports/ExtentReport.html',
                body: '''
<p>Hi Team,</p>
<p>Please find the automation execution summary below. The detailed Extent report is attached.</p>
<table border="1" cellpadding="6" cellspacing="0" style="border-collapse:collapse;font-family:Calibri,Arial;font-size:14px">
  <tr style="background:#1F3864;color:#ffffff"><th align="left">Item</th><th align="left">Value</th></tr>
  <tr><td><b>Job</b></td><td>${PROJECT_NAME}</td></tr>
  <tr><td><b>Build</b></td><td>#${BUILD_NUMBER}</td></tr>
  <tr><td><b>Status</b></td><td>${BUILD_STATUS}</td></tr>
  <tr><td><b>Total</b></td><td>${TEST_COUNTS,var="total"}</td></tr>
  <tr><td><b>Passed</b></td><td>${TEST_COUNTS,var="pass"}</td></tr>
  <tr><td><b>Failed</b></td><td>${TEST_COUNTS,var="fail"}</td></tr>
  <tr><td><b>Skipped</b></td><td>${TEST_COUNTS,var="skip"}</td></tr>
</table>
<p><b>Failed tests:</b></p>
${FAILED_TESTS}
<p>Console log: <a href="${BUILD_URL}console">${BUILD_URL}console</a></p>
<p>Regards,<br/>Lalith Kumar BV</p>
'''
            )
        }
    }
}
