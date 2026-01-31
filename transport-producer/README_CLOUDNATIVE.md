# transport-bff-cloudnative (RabbitMQ + Orquestación)

Este proyecto adapta tu **transport-bff** para seguir el esquema de RabbitMQ:

**Producer (productor)** → **Exchange** → **Queue** → **Consumer (consumidor)**

En esta versión:
- El **Producer** está dentro del backend: cuando creas/actualizas *Vehicle* o *Schedule*, publica un evento.
- El **Exchange** es `cloudnative.exchange` (direct).
- La **Queue** es `cloudnative.queue`.
- El **Consumer** es un listener `@RabbitListener` que recibe el evento y lo registra en logs (aquí puedes orquestar acciones reales).

## Levantar con Docker (local)

Requisitos: Docker Desktop

1) Desde la carpeta del proyecto:
```bash
docker compose up --build
```

2) RabbitMQ Management:
- URL: http://localhost:15672
- user/pass: `guest` / `guest`

3) Probar API (ejemplos)

### Crear un Vehicle
```bash
curl -X POST http://localhost:8080/api/vehicles \
  -H "Content-Type: application/json" \
  -d '{"plate":"AA-BB-11","brand":"Volvo","model":"X1","capacity":40}'
```

### Crear un Schedule
```bash
curl -X POST http://localhost:8080/api/schedules \
  -H "Content-Type: application/json" \
  -d '{"lineName":"L1","stopName":"Terminal","arrivalTime":"08:30:00"}'
```

Deberías ver en el log del backend:
- `[RabbitMQ] Published event ...`
- `[RabbitMQ] Consumed event ...`

## Dónde está cada componente

- Config RabbitMQ: `src/main/java/.../messaging/RabbitConfig.java`
- Producer: `TransportEventPublisher`
- Consumer: `TransportEventConsumer`
- Evento: `TransportEvent`
- Publicación desde servicios:
  - `VehicleService`
  - `ScheduleService`

## PROD (Oracle ADB Wallet)

Si vas a usar Oracle ADB, activa el perfil `prod` y monta el wallet.

En `docker-compose.yml` dejé un bloque comentado listo para habilitar.

> Ojo: tu error **"Unsupported Database: Oracle 19.0"** viene de Flyway.
> Por eso en `application-prod.properties` Flyway queda por defecto en `false` (usa scripts manuales o revisa versión/licencia).

