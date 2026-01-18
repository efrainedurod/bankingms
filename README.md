# Banking Microservices (Senior) – Spring Boot

## Descripción
Solución de microservicios para gestión bancaria básica, orientada a un escenario de evaluación senior, con comunicación asíncrona y separación de responsabilidades.

## Servicios
- **ms-clientes** (8081): gestión de clientes (`/api/clientes`)
- **ms-cuentas** (8082): gestión de cuentas, movimientos y reportes  
  (`/api/cuentas`, `/api/movimientos`, `/api/reportes`)

## Comunicación asíncrona
- Broker: Apache Kafka
- Topic: `clientes.events`
- **ms-clientes** publica eventos de creación/actualización de clientes
- **ms-cuentas** consume los eventos y mantiene un `cliente_snapshot` local, evitando dependencias síncronas para reportes

## Ejecución con Docker
El `docker-compose` levanta la infraestructura (PostgreSQL y Kafka).  
Los microservicios pueden ejecutarse desde el IDE o consola:

```bash
docker compose up -d

cd ms-clientes
mvn spring-boot:run

cd ../ms-cuentas
mvn spring-boot:run
