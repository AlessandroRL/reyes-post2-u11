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
# Taller CC: Strategy y Guard Clauses

Este laboratorio muestra la reducción de complejidad ciclomática al pasar de condicionales anidados y `switch` a `Strategy` y `Guard Clauses`.

## Estructura

- `src/main/java/com/reyes/post2/tallercc/model/` contiene `Pedido` y `Cliente`.
- `src/main/java/com/reyes/post2/tallercc/service/` contiene `EnvioService` y `CreditoService`.
- `src/main/java/com/reyes/post2/tallercc/strategy/` contiene `EstrategiaEnvio` y sus implementaciones.
- `src/test/java/com/reyes/post2/tallercc/service/` contiene las pruebas base y de regresión.
- `evidencias/` es la carpeta donde debes guardar las capturas PNG del taller.

## Comparativa de complejidad ciclomática

| Metodo | Antes | Despues | Cambio aplicado |
| --- | ---: | ---: | --- |
| `calcularEnvio` | 5 | 1 | Se reemplazó el `switch` por `Strategy` con inyección de `Map<String, EstrategiaEnvio>`. |
| `aprobarCredito` | 6 | 2 | Se sustituyó el arrow code por `Guard Clauses`. |

## Evidencias de SonarQube

Inserta aquí las capturas PNG generadas por ti:

- Análisis inicial: `evidencias/sonarqube-inicial.png`
- Quality Gate Passed: `evidencias/sonarqube-quality-gate-passed.png`

Ejemplo de inserción en el README cuando ya exista la imagen:

```md
![Quality Gate Passed](evidencias/sonarqube-quality-gate-passed.png)
```

## Reflexión sobre Open/Closed

Con `Strategy`, `EnvioService` deja de conocer las reglas concretas de cada tipo de envío. Solo delega en la estrategia correcta según la clave recibida.
Cuando se agrega un nuevo tipo de envío, basta con crear una nueva implementación de `EstrategiaEnvio` y registrarla como bean.
No es necesario modificar `EnvioService`, así que el comportamiento se extiende sin romper lo existente.
Eso reduce el riesgo de regresiones y hace más simple mantener el servicio.

## Verificación local

```bash
mvn test
```
