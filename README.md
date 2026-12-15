# P01 - Producto

Proyecto Maven sencillo para modelar un producto con código, nombre, precio y existencia. La clase protege su estado con campos privados e inmutables y rechaza datos inválidos al construir el objeto.

## Requisitos

- Java JDK 11
- Apache Maven 3.9.x (verificado con 3.9.16)
- Git 2.x
- Docker Desktop con Docker CLI (verificado con CLI 29.2.1; opcional para ejecutar las pruebas)
- Visual Studio Code 1.x (verificado con 1.149.0) con Java Extension Pack, Maven for Java y SonarQube for IDE (SonarLint)

El proyecto compila con `--release 11`. En VS Code, selecciona un JDK 11 desde **Java: Configure Java Runtime**. Las extensiones recomendadas están declaradas en `.vscode/extensions.json`.

Versiones usadas en la verificación local: Temurin JDK 11.0.30, Maven 3.9.16, Git 2.53.0, Docker Desktop 4.63.0 con Docker Engine/CLI 29.2.1 y VS Code 1.149.0.

## Clonar, compilar y probar

```powershell
git clone https://github.com/DN242005/p01-producto.git
cd p01-producto
mvn clean test
```

La ejecución correcta termina con `BUILD SUCCESS`. El resumen de pruebas queda en `target/surefire-reports/`.

Para comprobar que Maven se ejecuta con Java 11 en Windows PowerShell:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-11.0.30.7-hotspot'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
java -version
mvn -version
mvn clean test
```

También se pueden ejecutar las pruebas dentro de Docker (inicia Docker Desktop antes):

```powershell
docker build -t p01-producto:latest .
docker run --rm p01-producto:latest
```

El segundo comando ejecuta `mvn clean test` dentro del contenedor. La primera compilación descarga la imagen base de Maven y puede tardar varios minutos.

## Modelo y validaciones

`Producto` requiere código y nombre no vacíos, precio no nulo y no negativo, y existencia no negativa. Sus datos son privados y no se pueden modificar después de la creación. JUnit 5 verifica la creación válida y los rechazos de entradas inválidas.

## Estructura

```text
src/
  main/java/mx/edu/uv/producto/Producto.java
  test/java/mx/edu/uv/producto/ProductoTest.java
pom.xml
Dockerfile
```

## Evidencia

La salida de `mvn clean test` y el resumen Surefire permiten verificar el resultado de las pruebas. SonarQube for IDE está recomendado en VS Code para inspección local; el archivo de evidencia de entrega identifica el commit final.
