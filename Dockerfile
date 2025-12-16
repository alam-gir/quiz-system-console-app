FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copy everything inside src
COPY src /app/src

# Compile Java source files
RUN javac -d out $(find src -name "*.java")

# Run main class
CMD ["java", "-cp", "out", "main.QuizSystem"]
