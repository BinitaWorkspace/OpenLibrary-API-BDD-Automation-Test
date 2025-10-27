
## 📘 OpenLibrary API BDD Automation Tests
```
This project demonstrates API test automation using:
- Cucumber (BDD) for feature files and step definitions
- JUnit 5 as the test runner
- RestAssured for HTTP requests and response validation
- Hamcrest for expressive assertions
- SLF4J for logging
The target API under test is OpenLibrary Authors API.
```
## 🚀 Prerequisites
To run this project, Java 17+ and Maven 3.8+ needs to be installed and available in the system PATH.

- Java 17+ installed and JAVA_HOME configured
- Maven 3.8+ installed and available in PATH
- IDE of your choice (IntelliJ, Eclipse, VS Code)

if the path is not configured please configure it 

## Windows
🖥️ Windows
- Install JDK 17 (e.g., C:\Program Files\Java\jdk-17).
- Install Maven (e.g., C:\apache-maven-3.9.9).
- Set environment variables:
- JAVA_HOME → C:\Program Files\Java\jdk-17
- MAVEN_HOME → C:\apache-maven-3.9.9
- Update your Path variable to include:
    %JAVA_HOME%\bin
    %MAVEN_HOME%\bin
verify:
``` powershell
java -version
mvn -version
```

## 🍏 macOS
Edit the shell config (~/.zshrc or ~/.bash_profile)
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
export MAVEN_HOME=/usr/local/apache-maven-3.9.9
export PATH=$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH
Apply changes
```bash
source ~/.zshrc
```
verify:
```bash
java -version
mvn -version
```

## 📂 Project Structure

openlibrary-api-tests/
 ├── pom.xml
 └── src
     └── test
         ├── java
         │   └── com/example/api
         │       ├── runner/RunCucumberTest.java
         │       ├── steps/AuthorSteps.java
         │       └── hooks/Hooks.java
         └── resources
             ├── features/author.feature
             └── junit-platform.properties

## ⚙️ Dependencies
```
Key libraries (declared in pom.xml):
- io.cucumber:cucumber-java
- io.cucumber:cucumber-junit-platform-engine
- org.junit.jupiter:junit-jupiter
- io.rest-assured:rest-assured (+ json-path)
- org.hamcrest:hamcrest
- org.slf4j:slf4j-simple
```


## 📑 Reports & Evidence
target/
 ├── cucumber-report.html          # Human‑readable HTML report
 ├── cucumber-report.json          # JSON report (for dashboards/CI)
 ├── cucumber-report.xml           # JUnit XML report (for Jenkins, Azure DevOps, etc.)
 ├── surefire-reports/             # Standard Maven Surefire reports
 │    ├── TEST-*.xml               # JUnit XML test results
 │    └── *.txt                    # Console logs per test run
 ├── evidence/                     # Custom evidence folder (from Hooks.java)
 │    └── <ScenarioName>/          # One folder per scenario
 │         ├── response.json       # Raw API response body
 │         └── metadata.txt        # Status code, headers, response time
 └── test-classes/                      # Compiled test classes


## ▶️ Running the Tests
Run from project root:
```bash
mvn clean test
```



