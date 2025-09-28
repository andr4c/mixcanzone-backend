FROM eclipse-temurin:17-jre-alpine
ADD java -jar build/libs/mixcanzone-backend-0.0.1-SNAPSHOT.jar --spring.config.location=/mixcanzone-backend/application.properties /app/app.jar
CMD java -jar /app/app.jar