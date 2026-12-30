FROM eclipse-temurin:25-jdk AS extract
WORKDIR /workspace
COPY target/city-shop.jar city-shop.jar
RUN java -Djarmode=tools -jar city-shop.jar extract --layers --destination extracted

FROM eclipse-temurin:25-jre
WORKDIR /app
RUN groupadd --system cityshop \
    && useradd --system --gid cityshop --home-dir /app cityshop \
    && chown cityshop:cityshop /app

COPY --from=extract /workspace/extracted/dependencies/ ./
COPY --from=extract /workspace/extracted/spring-boot-loader/ ./
COPY --from=extract /workspace/extracted/snapshot-dependencies/ ./
COPY --from=extract /workspace/extracted/application/ ./

USER cityshop
RUN java -XX:AOTCacheOutput=app.aot -Dspring.profiles.active=dev \
    -Dspring.context.exit=onRefresh -Dshop.mail.max-per-hour=100 \
    -jar city-shop.jar

EXPOSE 8080
ENTRYPOINT ["java", "-XX:AOTCache=app.aot", "-jar", "city-shop.jar"]
