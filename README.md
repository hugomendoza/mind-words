# MindWords - Juego de Puzzle de Palabras Matemáticas

## Requisitos

- **Java 11 o superior**
- **Maven 3.6+**

## Instalación de Maven

### MacOS

```bash
sudo port install maven3
```

### Linux

```bash
sudo apt install maven
```

### Windows

```bash
choco install maven
```

## Inicializar el Proyecto

### Instalar dependencias

```bash
mvn install
```

### Ejecutar las pruebas unitarias

```bash
mvn test
```

### Generar documentación Javadoc

```bash
mvn javadoc:javadoc
```

```bash
mvn clean compile
```

### 3. Ejecutar las pruebas unitarias

```bash
mvn test
```

### 4. Generar documentación Javadoc

```bash
mvn javadoc:javadoc
```

> [!NOTE]
> Para consultar la documentación de JavaDoc ingresa a la siguiente ruta dentro del proyecto

```bash
target/site/index.html
```

### Crear Ejecutable jar

```bash
mvn package
```

### Ejecutar archivo JAR

```bash
java -jar target/mindwords-game-1.0.0.jar
```

### Limpiar directorio de salida

```bash
mvn clean compile
```
