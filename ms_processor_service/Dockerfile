FROM artifactory.apps.bancolombia.com/eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY applications/app-service/build/libs/*.jar service.jar
ENV JAVA_OPTS=" -XX:+UseContainerSupport -XX:MaxRAMPercentage=70 -Djava.security.egd=file:/dev/./urandom"
EXPOSE 8080
# Replace with a non-root user to avoid running the container with excessive privileges
# USER appuser
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar service.jar"]