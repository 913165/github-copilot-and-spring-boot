FROM eclipse-temurin:25-jre AS extract
WORKDIR /builder
COPY target/pet-hotel.jar application.jar
RUN java -Djarmode=tools -jar application.jar extract \
    --layers --destination extracted

FROM eclipse-temurin:25-jre
RUN groupadd --system hotel && \
    useradd --system --gid hotel --no-create-home hotel
WORKDIR /app
COPY --from=extract /builder/extracted/dependencies/ ./
COPY --from=extract /builder/extracted/spring-boot-loader/ ./
COPY --from=extract /builder/extracted/snapshot-dependencies/ ./
COPY --from=extract /builder/extracted/application/ ./
USER hotel:hotel
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "application.jar"]
