# Health API - Java + DevOps Practical Screening Exercise

## Overview

This project is a Spring Boot application developed as part of a Java + DevOps Practical Screening Exercise.

### It includes:

* REST API endpoint for health details
* CI/CD pipeline using GitLab CI
* Troubleshooting scenario handling
* Basic Linux commands

----------------------------------------------------------

## API Endpoint

### Endpoint:

```http
GET /health/details
```

### Response:

# Sample Response when BUILD_VERSION set

```json
{
    "appName": "health-api",
    "buildVersion": "1.0.0",
    "timestamp": "2026-05-01T04:53:36.976205100Z",
    "customValue": "Value from Configuration file"
}
```

# Sample Response when BUILD_VERSION not set

```json
{
    "appName": "health-api",
    "buildVersion": "NOT_SET",
    "timestamp": "2026-05-01T04:53:36.976205100Z",
    "customValue": "Value from Configuration file"
}
```

----------------------------------------------------------

## Configuration

### application.yaml

```yaml
app:
  name: health-api
  custom-value: "Value from Configuration file"
```

----------------------------------------------------------

## Environment Variable

```bash
BUILD_VERSION
```

Used in application via:

```java
System.getenv("BUILD_VERSION")
```

----------------------------------------------------------

## Run Locally

### Option 1 — Spring Tool Suite (STS)

```text
Right Click Project → Run As → Run Configurations
```

Add Environment Variable:

```text
Name  : BUILD_VERSION
Value : 1.0.0
```

Then:

```text
Apply → Run
```

---

### Option 2 — Command Prompt (CMD)

```bash
mvn clean install
set BUILD_VERSION=1.0.0
mvn spring-boot:run
```

---

### Option 3 — PowerShell

```powershell
mvn clean install
$env:BUILD_VERSION="1.0.0"
mvn spring-boot:run
```

---

### Option 4 — Git Bash

```bash
mvn clean install
export BUILD_VERSION=1.0.0
mvn spring-boot:run
```

---

### Verify Environment Variable

#### CMD:

```bash
echo %BUILD_VERSION%
```

#### PowerShell:

```powershell
echo $env:BUILD_VERSION
```

#### Git Bash:

```bash
echo $BUILD_VERSION
```

---

## Access API

```http
http://localhost:8080/health/details
```

---

## CI/CD Pipeline

### File:

```bash
.gitlab-ci.yml
```

### Stages:

* Build (compile code)
* Test (run unit tests)
* Package (generate JAR)
* Artifact storage

------------------------------------------------------------

## Troubleshooting Scenario

### Error:

```text
No such key 'secure.mode'
```

### Checks:

* Configuration file (application.yaml)
* Active Spring profile
* Property key usage in code

### Fix:

#Add property in yaml file
```
secure:
  mode: true
```

OR

#Provide default value 
```java
@Value("${secure.mode:false}")
```

### Prevention:

* Use @ConfigurationProperties
* Add validation
* Maintain environment configs

--------------------------------------------------------------

## Linux Commands

### View last 20 lines:

```bash
tail -n 20 application.log
```

### Check Java process:

```bash
ps -ef | grep java
```

# or

```bash
jps -l
```

### Export variable:

```bash
export BUILD_VERSION=1.0.0
```

### Find file:

```bash
find / -name "application.yaml"
```

---

## Tech Stack

* Java 17
* Spring Boot
* Maven
* GitLab CI/CD

---

## Build Project

```bash
mvn clean install
```

---

## Author

Submitted by: Divya Gupta
