# MS Pedidos

Microservicio de procesamiento de pedidos desarrollado con **Spring Boot + WebFlux + gRPC + MongoDB + Akka + SMPP**.

El objetivo del proyecto es demostrar los conocimientos construcciones de microservicios, y 
entendimientos de tecnologías nuevas, usando asicronía y
manteniendo una arquitectura limpia basada en 
**puertos y adaptadores (hexagonal)**.

---

# Tecnologías utilizadas

- Java 17
- Spring Boot 3
- Spring WebFlux
- Spring Data MongoDB Reactive
- gRPC
- Akka Classic Actors
- MongoDB
- Cloudhopper SMPP
- Log4j2
- Spring Actuator
- Docker

---

# Arquitectura

El proyecto sigue un enfoque de **arquitectura hexagonal** 
separando: el dominio, la aplicación y la infraestructura 


# Pasos para usar el sistema

Desde gradle ejecutar 

./gradlew clean build

Esto generará un arhivo
build/libs/ms-pedidos-1.0-SNAPSHOT.jar

Construir la imagen docker

docker build -t ms-pedidos .

Levantar con docker compose

docker compose up -d --build


Endpoints
Obtener el estado de un pedido
curl http://localhost:9898/api/v1/orders/PEDIDO-200/status

Contar pedidos por rango de fechas
curl "http://localhost:9898/api/v1/orders/count?from=2026-01-01T00:00:00Z&to=2026-12-31T23:59:59Z"


Endpoint gRPC
localhost:9090

Servicio
OrderGrpcService

Método
CreateOrder

Colecciones de prueba
docs/
que contiene las colecciones de Postman para probar:
REST API
gRPC API
Solo debes importarlas en Postman.


# Autor
Proyecto desarrollado por:
Byron Segovia
