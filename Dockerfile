# Use official OpenJDK image
FROM openjdk:17-slim

# Set working directory
WORKDIR /app

# Copy the lib directory with Gson
COPY lib/ /app/lib/

# Copy Java source files
COPY src/main/java/ /app/src/main/java/

# Copy webapp files
COPY src/main/webapp/ /app/src/main/webapp/

# Create bin directory for compiled classes
RUN mkdir -p /app/bin

# Compile Java files
RUN javac -d /app/bin -cp "/app/lib/gson-2.8.9.jar" /app/src/main/java/com/datalog/*.java

# Expose port 8080
EXPOSE 8080

# Run the application
CMD ["java", "-cp", "/app/bin:/app/lib/gson-2.8.9.jar", "com.datalog.Main"]
