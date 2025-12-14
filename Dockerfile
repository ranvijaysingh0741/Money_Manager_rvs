FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/money_manager_rvs-0.0.1-SNAPSHOT.jar money_manager_rvs-v1.0.jar
EXPOSE 9090
ENTRYPOINT ["java", "-jar", "money_manager_rvs-v1.0.jar"]
