# Build stage
FROM eclipse-temurin:8-jdk
EXPOSE 8080
ADD target/spring-docker-tester.jar spring-docker-tester.jar
ENTRYPOINT ["java","-jar","/spring-docker-tester.jar"]
