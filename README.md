# CloudNative Orquestación RabbitMQ (Producer/Consumer)

Este paquete incluye **3 contenedores**:
- **rabbitmq** (broker + management UI)
- **transport-producer** (tu servicio adaptado como **producer**)
- **cloudnative-consumer** (servicio **consumer** que recibe y procesa eventos)

## Requisitos
- Docker Desktop / Docker Engine
- Puertos libres: 8080, 8081, 5672, 15672

## Levantar todo
```bash
docker compose up --build
```

## RabbitMQ UI
- http://localhost:15672
- user/pass: `guest` / `guest`

## Probar el flujo (producer -> exchange -> queue -> consumer)

### 1) Crear un Schedule (Producer)
```bash
curl -X POST http://localhost:8080/api/schedules \
  -H "Content-Type: application/json" \
  -d '{"lineName":"L1","stopName":"Central","arrivalTime":"10:30:00"}'
```

El producer publica un evento a:
- exchange: `cloudnative.events.x`
- routing key: `shipment.created`
- queue: `cloudnative.events.q`

### 2) Ver mensajes procesados (Consumer)
```bash
curl http://localhost:8081/api/events
```

## Configuración (env)
En `docker-compose.yml` se pasan:
- `RABBIT_HOST=rabbitmq`
- `RABBIT_PORT=5672`
- Producer: `SPRING_PROFILES_ACTIVE=local` (H2 en memoria + Flyway OFF)

## Siguiente paso (AWS)
Cuando esto esté OK local, te dejo el “camino feliz” para:
- EC2 (Docker Compose) + API Gateway + JWT authorizer
- o EKS (K8s) + Ingress / ALB + API Gateway
