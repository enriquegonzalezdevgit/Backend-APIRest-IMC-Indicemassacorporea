# API de índice de masa corporal

API REST con Spring Boot y PostgreSQL que guarda los datos (nombre, edad, peso y altura) usados para calcular el IMC. El frontend en Angular está en `Frontend-Angular-IMC-Indicemassacorporea`.

## Puesta en marcha

Requiere Java 17 y PostgreSQL.

```bash
createdb bd_imc
export JDBC_DATASOURCE_PASSWORD=...
./mvnw spring-boot:run
```

| Variable | Valor por defecto |
| --- | --- |
| `JDBC_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/bd_imc` |
| `JDBC_DATASOURCE_USERNAME` | `postgres` |
| `CORS_ORIGIN` | `http://localhost:4200` |

## Endpoints

| Método | Ruta |
| --- | --- |
| GET, POST | `/api/persona/` |
| GET, PUT, DELETE | `/api/persona/{id}` |

`peso` se expresa en kilos y admite decimales; `altura`, en centímetros enteros.

## Pruebas

`./mvnw test` (usa una base de datos en memoria).
