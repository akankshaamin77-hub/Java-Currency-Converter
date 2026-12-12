
FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY . .

RUN javac --add-modules jdk.httpserver Main.java CurrencyConverter.java Server.java

EXPOSE 8080

CMD ["java", "--add-modules", "jdk.httpserver", "Server"]
