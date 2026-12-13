# ISO2-2026-GrupoC.04-Testing-P2

Problema 2 (ET.02.03) de la segunda entrega de Ingeniería del Software II, grupo C.04.

El programa determina qué tipo de beca corresponde a un estudiante universitario según su nota media, renta familiar, distancia al campus, grado de discapacidad y número de hermanos.

## Tipos de becas

| Beca | Condiciones |
|---|---|
| Excelencia | Nota ≥ 8,5 y renta < 30.000 € |
| Inclusión | Discapacidad ≥ 33 % y nota ≥ 5 |
| Residencia | Nota ≥ 6,5 y < 8,5, renta < 20.000 € y distancia > 50 km |
| Familia Numerosa | Nota ≥ 5, renta < 15.000 € y 3 o más hermanos |

Si un estudiante cumple varias condiciones, se asigna la primera beca de la tabla (orden de prioridad: Excelencia, Inclusión, Residencia, Familia Numerosa). Si no cumple ninguna, el resultado es `Ninguna`.

## Estructura

- `src/main/java/com/iso2/Estudiante.java`: datos del estudiante y validaciones (lanza `IllegalArgumentException` si son incorrectos).
- `src/main/java/com/iso2/CalculadoraBecas.java`: reglas para determinar la beca.
- `src/main/java/com/iso2/Problema2.java`: ejecución de ejemplo y método original conservado por compatibilidad.
- `src/test/java/com/iso2/Problema2Test.java`: casos de prueba en JUnit.
- `docs/ISO2-2026-GrupoC.04-Testing-P2.pdf`: memoria del ejercicio teórico (diseño de casos de prueba).
- `docs/Enunciado-T2-2026-27.pdf`: enunciado del trabajo.

## Compilación y ejecución

```bash
mvn compile
java -cp target/classes com.iso2.Problema2
```

## Pruebas y cobertura

```bash
mvn clean verify
```

Ejecuta los tests con Surefire y genera el informe de cobertura de JaCoCo en `target/site/jacoco/index.html`. El build falla si la cobertura de líneas es inferior al 80 %. Los resultados están en la wiki del repositorio (página *Informe de testing*).

## Organización del trabajo

| Paso | Tarea | Pareja | Integrantes | Rama |
|---|---|---|---|---|
| Paso 1 | Implementación del programa | Pareja 2 | Helena Simarro, Tomás | `develop` |
| Paso 2 | Diseño de los casos de prueba | Pareja 3 | Óscar Javier, Gonzalo Galdeano, Sergio Cid | `docs` |
| Paso 3 | Implementación de las pruebas JUnit | Pareja 1 | Carlos Albacete, Andrés Martín | `hotfix` |
