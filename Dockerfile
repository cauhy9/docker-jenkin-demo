FROM openjdk:17-jdk-slim 
EXPOSE 8092
ADD target/jenkin.jar   docker-jenkin-demo-0.0.1-SNAPSHOT.jar
ENTRYPOINT [ "java","-jar","jenkin.jar" ]