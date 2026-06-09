FROM openjdk:27-ea-17-oraclelinux9

LABEL author="puneet@crazybytes.com"

COPY target/accounts-0.0.1-SNAPSHOT.jar accounts.jar

ENTRYPOINT ["java", "-jar", "accounts.jar"]