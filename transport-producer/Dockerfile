# ---- build stage ----
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -DskipTests package

# ---- runtime stage ----
FROM eclipse-temurin:17-jre
RUN apt-get update && apt-get install -y libnss3 ca-certificates && rm -rf /var/lib/apt/lists/*
WORKDIR /app

COPY --from=build /workspace/target/*.jar /app/app.jar

# El wallet se monta vía docker-compose en /app/wallet
ENV TNS_ADMIN=/app/wallet

# Deja JAVA_OPTS libre para overrides, pero con defaults seguros para wallet
ENV JAVA_OPTS="-Doracle.net.tns_admin=/app/wallet -Doracle.net.ssl_server_dn_match=false"

EXPOSE 8080
ENTRYPOINT ["sh","-lc","java $JAVA_OPTS -jar /app/app.jar"]
