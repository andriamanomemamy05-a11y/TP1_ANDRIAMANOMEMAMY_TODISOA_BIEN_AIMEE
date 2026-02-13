# Dockerfile
FROM quay.io/wildfly/wildfly:31.0.0.Final-jdk17

# Copie le WAR compilé dans le répertoire deployments de WildFly
COPY target/products-api-1.0-SNAPSHOT.war /opt/jboss/wildfly/standalone/deployments/

# Expose le port HTTP de WildFly
EXPOSE 8080

# Démarre WildFly
CMD ["/opt/jboss/wildfly/bin/standalone.sh", "-b", "0.0.0.0"]
