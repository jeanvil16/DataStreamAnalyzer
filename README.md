# Data Stream Analyzer - Log Analysis System

A real-time log analysis web application built with Java and HTML.

## Features

- Real-time log processing and analysis
- Interactive dashboard with live updates
- Multiple chart visualizations (Bar, Doughnut, Line charts)
- Statistics tracking (total logs, unique users, errors, warnings)
- Color-coded log entries
- Docker support for easy deployment

## Technologies

- Backend: Java 17+
- Frontend: HTML5 (with embedded CSS & JavaScript)
- Charts: Chart.js
- JSON: Gson
- Containerization: Docker

## How to Run

### Option 1: Run with Docker (Recommended)

1. Make sure Docker is installed and running
2. Double-click `docker-build.bat` to build the image
3. Double-click `docker-run.bat` to start the container
4. Open browser: `http://localhost:8080`
5. To stop: Double-click `docker-stop.bat`

**Or use command line:**
```bash
docker build -t data-stream-analyzer .
docker run -d -p 8080:8080 --name data-stream-analyzer data-stream-analyzer
```

**Using Docker Compose:**
```bash
docker-compose up -d
docker-compose down
```

### Option 2: Run Directly with Java

1. Double-click `compile.bat` to compile
2. Double-click `run.bat` to start the server
3. Open browser: `http://localhost:8080`

**Or use command line:**
```bash
javac -d bin -cp "lib\gson-2.8.9.jar" src\main\java\com\datalog\*.java
java -cp "bin;lib\gson-2.8.9.jar" com.datalog.Main
```

## Project Structure

```
DataLog/
├── Dockerfile                    # Docker configuration
├── docker-compose.yml            # Docker Compose file
├── src/
│   └── main/
│       ├── java/com/datalog/     # Java backend code
│       └── webapp/               # HTML frontend
├── lib/                          # External libraries (Gson)
└── bin/                          # Compiled classes
```

## Docker Commands

- **Build**: `docker build -t data-stream-analyzer .`
- **Run**: `docker run -d -p 8080:8080 --name data-stream-analyzer data-stream-analyzer`
- **View logs**: `docker logs -f data-stream-analyzer`
- **Stop**: `docker stop data-stream-analyzer`
- **Remove**: `docker rm data-stream-analyzer`

## Author

Java OOP Project - Data Stream Analyzer
