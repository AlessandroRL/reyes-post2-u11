# Taller CC: Strategy y Guard Clauses

Este proyecto documenta la reducción de complejidad ciclomática al refactorizar dos decisiones condicionales clásicas: un `switch` con smell de decisión y un bloque anidado tipo arrow code.

## Smells encontrados

- `Switch Statement smell` en `calcularEnvio(Pedido pedido, String tipoEnvio)`.
- `Arrow code` en `aprobarCredito(Cliente c, double monto)`.

## Técnicas aplicadas

- `Replace Conditional with Polymorphism` para mover la lógica de envío a `EstrategiaEnvio`.
- `Strategy` para resolver `ESTANDAR`, `EXPRESS`, `MISMO_DIA` y `GRATIS` sin modificar `EnvioService`.
- `Guard Clauses` para simplificar `aprobarCredito` y cortar temprano los casos inválidos.

## Estructura relevante

- `src/main/java/com/reyes/post2/tallercc/service/EnvioService.java`
- `src/main/java/com/reyes/post2/tallercc/service/CreditoService.java`
- `src/main/java/com/reyes/post2/tallercc/strategy/EstrategiaEnvio.java`
- `src/main/java/com/reyes/post2/tallercc/strategy/`
- `src/test/java/com/reyes/post2/tallercc/service/`
- `evidencias/`

## Comparativa de métricas

| Metodo | CC antes | CC despues | Cambio |
| --- | ---: | ---: | --- |
| `calcularEnvio` | 5 | 1 | La decisión por tipo de envío se delega a estrategias concretas. |
| `aprobarCredito` | 6 | 2 | Se reemplazaron bloques anidados por guard clauses. |

## Evidencias

### Análisis inicial

![Captura inicial de SonarQube](evidencias/captura-inicial.png)

### Quality Gate Passed

![Quality Gate Passed de SonarQube](evidencias/captura-final.png)

## Reflexión sobre Open/Closed Principle

Con `Strategy`, `EnvioService` deja de conocer las reglas concretas de cada tipo de envío y solo delega el cálculo a la implementación registrada por Spring.
Si mañana aparece un nuevo tipo de envío, basta con crear otra clase que implemente `EstrategiaEnvio`.
No hace falta tocar `EnvioService`, así que el comportamiento se extiende sin reabrir el código ya probado.
Eso reduce el acoplamiento, facilita el mantenimiento y hace más segura la evolución del módulo.

## Verificación local

```bash
mvn test
```

```bash
cmd /c "cd /d C:\Users\ACER\reyes-post2-u11 && mvn -Dsonar.host.url=http://localhost:9000 -Dsonar.login=TU_TOKEN -Dsonar.projectKey=reyes-post2-u11 -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml -Dsonar.qualitygate.wait=true sonar:sonar"
```
