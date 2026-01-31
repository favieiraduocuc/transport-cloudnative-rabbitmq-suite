# transport-bff-backend (Spring Boot + Oracle + Security)

Microservicio **BFF** para el caso:
> "Gestión y monitorización en tiempo real del transporte público (vehículos y horarios)".

Incluye:
- CRUD REST: **Vehicles** y **Schedules** (GET/POST/PUT/DELETE) ✔
- Persistencia en **Oracle** vía JPA ✔
- Migraciones **Flyway** (crea tablas y datos demo) ✔
- Backend securitizado (BFF) con **Spring Security** como **Resource Server JWT** ✔
- Postman Collection incluida ✔
- Dockerfile + docker-compose con Oracle Free (para desarrollo local) ✔

## Endpoints
- Público (sin token): `GET /api/public/ping`
- Protegidos (con token):  
  - `GET/POST/PUT/DELETE /api/vehicles`  
  - `GET/POST/PUT/DELETE /api/schedules`

## Cómo ejecutar (local, sin Docker)
1) Levanta Oracle (local o cloud).  
2) Edita `src/main/resources/application.properties` (o usa variables de entorno).
3) Ejecuta:
```bash
mvn spring-boot:run
```

## Cómo ejecutar con Docker
```bash
docker compose up --build
```
- Oracle: `localhost:1521` (Service: `FREEPDB1`)  
- App: `http://localhost:8080`

## Importante: Seguridad / IDaaS (lo que debes cambiar)
Este proyecto está listo para validar **JWT** desde un IDaaS, pero debes configurar **la URL real** del JWK Set:

- Propiedad: `idaas.jwk-set-uri`
- Variable: `IDAAS_JWK_SET_URI`

Ejemplo Azure B2C (formato típico):
`https://<tenant>.b2clogin.com/<tenant>.onmicrosoft.com/<policy>/discovery/v2.0/keys`

> Si tu IDaaS soporta `issuer-uri` estándar, puedes usar:
> `spring.security.oauth2.resourceserver.jwt.issuer-uri=...`
> y **eliminar** el bean `jwtDecoder()` en `SecurityConfig`.

### Postman
La colección viene con variable `{{baseUrl}}` y `{{token}}`.
- Setea `token` con un JWT válido entregado por el IDaaS.


## OCI Wallet (Oracle Autonomous DB)
Este proyecto ya incluye las dependencias necesarias para conectar a **Oracle Autonomous (ATP/ADW) con Wallet**:
- `ojdbc11`, `ucp`, `oraclepki`, `osdt_core`, `osdt_cert`

### Opción Docker (recomendada)
1. Descarga tu Wallet desde OCI (archivo ZIP) y descomprímelo en una carpeta llamada `wallet/` al lado de este proyecto.
2. Edita `docker-compose.oci.yml` y cambia:
   - `DB_URL` (alias `db_high` por el alias real de tu `tnsnames.ora`, por ejemplo `BDBECASCHILE_high`)
   - `DB_USERNAME` (por lo general `ADMIN`)
   - `DB_PASSWORD`
3. Levanta solo el backend:
   ```bash
   docker compose -f docker-compose.oci.yml up --build
   ```

### Opción local (sin Docker)
- Define `TNS_ADMIN` apuntando a la carpeta del wallet:
  - Windows (PowerShell):
    ```powershell
    $env:TNS_ADMIN="C:\ruta\a\wallet"
    ```
  - Linux/macOS:
    ```bash
    export TNS_ADMIN=/ruta/a/wallet
    ```
- Usa una URL JDBC con alias:
  `jdbc:oracle:thin:@<ALIAS>?TNS_ADMIN=<CARPETA_WALLET>`
