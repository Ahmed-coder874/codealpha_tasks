# Jenkins Remoting Project

## Project Overview

This project was completed as part of the **CodeAlpha DevOps Internship**.

The objective of this project is to understand Jenkins distributed build execution using a **Jenkins Controller-Agent architecture**.

In this project, a Jenkins Controller was configured and a Jenkins Agent was created on the same Windows machine. A build job was successfully executed remotely on the Jenkins Agent using Jenkins Remoting.

---

## Objective

The main goals of this project are:

- Understand Jenkins Controller-Agent architecture
- Configure Jenkins Agents
- Execute builds on remote nodes
- Learn Jenkins Remoting communication
- Demonstrate distributed build execution

---

## Technologies Used

- Jenkins 2.568.1
- Java 25 LTS
- Jenkins Remoting
- Windows 11
- Command Prompt
- Git

---

## Architecture

```
+------------------------------+
|    Jenkins Controller        |
|    localhost:8081            |
|                              |
|    Manages Build Jobs        |
+--------------+---------------+
               |
               |
               v
+------------------------------+
|       Jenkins Agent          |
|       CodeAlpha-Agent        |
|       Windows 11             |
|                              |
|       Executes Builds        |
+------------------------------+
```

---

## Project Structure

```
CodeAlpha_JenkinsRemoting
│
├── README.md
│
├── screenshots
│   ├── 01-jenkins-dashboard.png
│   ├── 02-agent-online.png
│   └── 03-build-success.png
│
├── demo-project
│
└── agent
    └── agent.jar
```

---

## Prerequisites

Before running this project, make sure you have:

- Java installed
- Jenkins installed
- Git installed
- Windows operating system
- Stable internet connection for Jenkins plugins

Check Java:

```bash
java -version
```

---

# Implementation Steps

## 1. Installed Jenkins Controller

- Installed Jenkins on Windows.
- Configured Jenkins Controller.
- Changed Jenkins port from 8080 to 8081.
- Accessed Jenkins dashboard through:

```
http://localhost:8081
```

---

## 2. Created Jenkins Agent

Created a new Jenkins node:

```
CodeAlpha-Agent
```

Agent configuration:

```
Remote Root Directory:

G:\CodeAlpha_JenkinsRemoting\agent
```

Agent Label:

```
windows-agent
```

---

## 3. Connected Jenkins Agent

The Jenkins Agent was connected using Jenkins Remoting with WebSocket communication.

Agent status:

```
CodeAlpha-Agent - Online
```

The Controller successfully communicated with the Agent.

---

## 4. Created Jenkins Build Job

Created a Jenkins Freestyle project:

```
demo-item
```

Configured the job to execute on:

```
CodeAlpha-Agent
```

---

## 5. Executed Remote Build

The Jenkins Controller assigned the build task to the Agent.

The Agent executed the build successfully.

---

# Build Output

Jenkins console output:

```
Building remotely on CodeAlpha-Agent (windows-agent)

Hello from Jenkins Agent

Build executed successfully on CodeAlpha-Agent

Finished: SUCCESS
```

---

# How to Run the Build

1. Open Jenkins Dashboard

```
http://localhost:8081
```

2. Open:

```
demo-item
```

3. Click:

```
Build Now
```

4. Check:

```
Console Output
```

5. Verify:

```
Finished: SUCCESS
```

---

# Screenshots

The project contains screenshots showing:

### Jenkins Dashboard

Shows Jenkins Controller running successfully.

```
screenshots/01-jenkins-dashboard.png
```

---

### Agent Connection

Shows:

```
CodeAlpha-Agent - Online
```

```
screenshots/02-agent-online.png
```

---

### Successful Remote Build

Shows:

```
Building remotely on CodeAlpha-Agent
Finished: SUCCESS
```

```
screenshots/03-build-success.png
```

---

# Learning Outcomes

Through this project, I learned:

- Jenkins installation and configuration
- Jenkins Controller-Agent architecture
- Creating and managing Jenkins Nodes
- Jenkins Remoting communication
- Running distributed builds
- Executing jobs on remote agents
- Understanding CI/CD concepts

---

# Conclusion

This project demonstrates Jenkins distributed build functionality using a Controller-Agent architecture.

The Jenkins Controller successfully assigned a build task to the Jenkins Agent, and the Agent executed the build remotely using Jenkins Remoting.

---

# Author

**Sheik Ahmed**

CodeAlpha DevOps Internship