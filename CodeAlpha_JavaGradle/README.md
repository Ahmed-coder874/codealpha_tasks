# CodeAlpha Java Gradle Project

## Project Overview

This project was completed as part of the **CodeAlpha DevOps Internship**.

The objective of this project is to create a Java application using **Gradle build automation**. This project demonstrates Java development, Gradle configuration, dependency management, automated testing, and the complete build lifecycle.

The application is built, tested, and executed using Gradle commands.

---

## Technologies Used

- Java 25 LTS
- Gradle 9.6.1
- JUnit Jupiter (JUnit 5)
- Git
- GitHub
- Visual Studio Code

---

## Project Structure

```
CodeAlpha_JavaGradle/
│
├── README.md
├── settings.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
│
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
│
└── app/
    │
    ├── build.gradle
    │
    └── src/
        │
        ├── main/
        │   └── java/
        │       └── org/
        │           └── example/
        │               └── App.java
        │
        └── test/
            └── java/
                └── org/
                    └── example/
                        └── AppTest.java
```

---

## Prerequisites

Before running this project, make sure you have installed:

- Java Development Kit (JDK)
- Gradle
- Git
- Visual Studio Code or any Java-supported IDE

Check Java installation:

```bash
java -version
```

Check Gradle installation:

```bash
gradle -version
```

---

## Installation

### Clone the Repository

```bash
git clone <your-github-repository-url>
```

### Navigate to Project Directory

```bash
cd CodeAlpha_JavaGradle
```

---

## Running the Application

To run the Java application:

### Windows

```bash
gradlew.bat run
```

### Linux/macOS

```bash
./gradlew run
```

### Application Output

```
=================================
CodeAlpha DevOps Internship - Java Gradle Project
Build Automation Successful!
=================================
```

---

## Running Tests

This project uses **JUnit Jupiter** for automated testing.

Run tests using:

### Windows

```bash
gradlew.bat test
```

### Linux/macOS

```bash
./gradlew test
```

Successful test execution:

```
BUILD SUCCESSFUL
```

---

## Building the Project

To compile the application, run tests, and create build files:

### Windows

```bash
gradlew.bat build
```

### Linux/macOS

```bash
./gradlew build
```

Successful build output:

```
BUILD SUCCESSFUL
```

---

## Gradle Commands Used

### Clean Previous Builds

```bash
gradlew.bat clean
```

### Run Application

```bash
gradlew.bat run
```

### Execute Unit Tests

```bash
gradlew.bat test
```

### Build Complete Project

```bash
gradlew.bat build
```

---

## Testing Report

After running tests, Gradle generates a test report.

Location:

```
app/build/reports/tests/test/index.html
```

The report contains:
- Test execution details
- Test results
- Passed/failed test cases

---

## Screenshots

### Project Structure

![Project Structure](screenshots/project-structure.png)

### Gradle Version

![Gradle Version](screenshots/gradle-version.png)

### Application Running

![Application Running](screenshots/application-running.png)

### Test Success

![Test Success](screenshots/test-success.png)

### Build Success

![Build Success](screenshots/build-success.png)

Example:

```
screenshots/
│
├── project-structure.png
├── gradle-build-success.png
├── application-output.png
└── test-success.png
```

---

## Project Workflow

```
Create Java Application
          |
          ↓
Configure Gradle Build
          |
          ↓
Write Application Code
          |
          ↓
Create Unit Tests
          |
          ↓
Run Gradle Test
          |
          ↓
Build Application
          |
          ↓
Successful Execution
```

---

## Learning Outcomes

Through this project, I learned:

- Java application development
- Gradle project setup and configuration
- Build automation using Gradle
- Dependency management
- Unit testing using JUnit Jupiter
- Running automated builds
- Understanding Java project structure
- Version control using Git and GitHub

---

## Future Improvements

Possible improvements:

- Add GitHub Actions CI/CD workflow
- Add more unit test cases
- Create a REST API using Spring Boot
- Containerize the application using Docker

---

## Author

**Sheik Ahmed**

CodeAlpha DevOps Internship