# Selenium Jenkins Practice

Selenium 4 + Java 21 + TestNG + Maven practice project, run by Jenkins with the report e-mailed.

## Tests
| Class | Test | Site |
|---|---|---|
| LoginTest | verifyValidLogin, verifyInvalidPasswordShowsError, verifyInvalidUsernameShowsError | the-internet.herokuapp.com/login |
| WikipediaTest | verifyWikipediaHomeTitle, verifySearchOpensArticle | wikipedia.org |
| SeleniumSiteTest | verifySeleniumHomeTitle | selenium.dev |

## Run locally
```
mvn clean test                    # Chrome with a window
mvn clean test -Dheadless=true    # Chrome without a window (what Jenkins uses)
```
Report: `reports/ExtentReport.html`

## Jenkins
`Jenkinsfile` checks out the repo, runs `mvn clean test -Dheadless=true`, publishes the
TestNG/JUnit results, archives the Extent report and e-mails it to the `RECIPIENTS` parameter.
It also runs on weekdays at 6:30 PM IST.

Jenkins needs: Maven tool named `Maven3`, the Email Extension plugin with SMTP set up,
and Chrome installed on the Jenkins machine.
