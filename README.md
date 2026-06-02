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
