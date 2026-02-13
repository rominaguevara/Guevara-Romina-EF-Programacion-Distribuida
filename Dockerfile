FROM eclipse-temurin:21.0.7_6-jre-alpine-3.21

ENV LANGUAGE='en_US:en'

RUN  mkdir /app
WORKDIR /app

COPY build/quarkus-app/lib ./lib
COPY build/quarkus-app/quarkus ./quarkus
COPY build/quarkus-app/app ./app
COPY build/quarkus-app/quarkus-run.jar app.jar

CMD ["java", "-jar", "app.jar"]


# docker build -t todo-app .
# docker build -t rominaguevara/todo-app-rg .
# docker push rominaguevara/todo-app-rg