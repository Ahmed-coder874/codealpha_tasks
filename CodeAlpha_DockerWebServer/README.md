# CodeAlpha Docker Web Server

## Project Overview

This project was completed as part of the **CodeAlpha DevOps Internship**.

The objective of this project is to containerize a simple static website using **Docker** and serve it through the **Nginx** web server. The project demonstrates the basic Docker workflow, including creating a Docker image, running a container, and accessing the application through a web browser.

---

## Technologies Used

* Docker
* Nginx
* HTML5
* CSS3
* Git
* GitHub

---

## Project Structure

```text
CodeAlpha_DockerWebServer/
│
├── Dockerfile
├── index.html
├── style.css
├── README.md
└── screenshots/
```

---

## Prerequisites

Before running this project, make sure you have:

* Docker Desktop installed
* Docker Engine running
* A web browser (Chrome, Edge, Firefox, etc.)

---

## Installation and Execution

### 1. Clone the repository

```bash
git clone https://github.com/Ahmed-coder874/CodeAlpha_DockerWebServer.git
```

### 2. Navigate to the project folder

```bash
cd CodeAlpha_DockerWebServer
```

### 3. Build the Docker image

```bash
docker build -t codealpha-webserver .
```

### 4. Run the Docker container

```bash
docker run -d -p 8080:80 --name codealpha-container codealpha-webserver
```

### 5. Open the application

Visit:

```text
http://localhost:8080
```

---

## Docker Commands Used

### View Docker images

```bash
docker images
```

### View running containers

```bash
docker ps
```

### View all containers

```bash
docker ps -a
```

### Stop the container

```bash
docker stop codealpha-container
```

### Start the container

```bash
docker start codealpha-container
```

### View container logs

```bash
docker logs codealpha-container
```

---

## Screenshots

### Webpage Running

![Docker Web Server](screenshots/webpage.png)

### Docker Build Successful

![Docker Build](screenshots/docker-build.png)

### Docker Image Created

![Docker Images](screenshots/docker-images.png)

### Running Container

![Docker PS](screenshots/docker-ps.png)

---

## Learning Outcomes

Through this project, I learned:

* Docker fundamentals
* Docker image creation
* Writing a Dockerfile
* Running and managing Docker containers
* Port mapping between host and container
* Serving a static website using Nginx
* Basic container lifecycle management

---

## Author

**Sheik Ahmed**

CodeAlpha DevOps Internship
