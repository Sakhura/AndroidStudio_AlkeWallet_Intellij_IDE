# Guía de Configuración en IntelliJ IDEA con JDK 21

## 📝 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:
- IntelliJ IDEA (Community Edition o Ultimate)
- JDK 21 (Oracle JDK o OpenJDK)
- Maven (generalmente incluido en IntelliJ)

## 🔧 Instalación de JDK 21

### Opción 1: Descargar JDK 21 manualmente

1. **Descargar JDK 21:**
   - Oracle JDK: https://www.oracle.com/java/technologies/downloads/#java21
   - OpenJDK: https://jdk.java.net/21/

2. **Instalar según tu sistema operativo:**
   - **Windows**: Ejecutar el instalador `.exe`
   - **macOS**: Ejecutar el instalador `.dmg`
   - **Linux**: Extraer el archivo `.tar.gz` en `/usr/lib/jvm/`

### Opción 2: Instalar desde IntelliJ IDEA

1. Abrir IntelliJ IDEA
2. File → Project Structure (Ctrl+Alt+Shift+S)
3. Platform Settings → SDKs
4. Click en el botón "+" → Download JDK
5. Seleccionar:
   - Version: 21
   - Vendor: Oracle OpenJDK o Amazon Corretto
6. Click en "Download"

## 🚀 Configuración del Proyecto en IntelliJ IDEA

### Paso 1: Importar el Proyecto

1. **Abrir IntelliJ IDEA**

2. **Importar proyecto:**
   - Click en "Open" en la pantalla de bienvenida
   - O: File → Open (si ya tienes un proyecto abierto)

3. **Seleccionar el proyecto:**
   - Navegar a la carpeta `AlkeWallet`
   - Seleccionar la carpeta completa
   - Click en "OK"

4. **IntelliJ detectará automáticamente que es un proyecto Maven:**
   - Verás un mensaje: "Maven project detected"
   - Click en "Import Maven Projects"

### Paso 2: Configurar JDK 21

1. **Abrir Project Structure:**
   - File → Project Structure
   - O presionar: `Ctrl+Alt+Shift+S` (Windows/Linux) o `⌘+;` (macOS)

2. **Configurar el SDK del proyecto:**
   - En el panel izquierdo, seleccionar "Project"
   - SDK: Seleccionar o agregar JDK 21
   - Si no aparece JDK 21:
     - Click en "Edit" → "+" → "Download JDK"
     - O "Add SDK" → "JDK" → Navegar a la ubicación del JDK 21
   - Language Level: Seleccionar "21 - Record patterns, pattern matching for switch"

3. **Configurar módulos:**
   - En el panel izquierdo, seleccionar "Modules"
   - En la pestaña "Sources":
     - Verificar que `src/main/java` esté marcado como "Sources"
     - Verificar que `src/test/java` esté marcado como "Tests"
   - En la pestaña "Dependencies":
     - Module SDK: Seleccionar "Project SDK (21)"

4. **Click en "Apply" y luego "OK"**

### Paso 3: Configurar Maven

1. **Abrir configuración de Maven:**
   - File → Settings (Windows/Linux) o IntelliJ IDEA → Preferences (macOS)
   - Build, Execution, Deployment → Build Tools → Maven

2. **Verificar configuración:**
   - Maven home path: Debería detectarse automáticamente
   - User settings file: Por defecto está bien
   - Local repository: Por defecto está bien

3. **Importar cambios de Maven:**
   - Click derecho en `pom.xml`
   - Maven → Reload Project
   - O click en el icono de Maven en el panel lateral derecho → Reload All Maven Projects

### Paso 4: Configurar Run Configuration

1. **Crear configuración de ejecución:**
   - Click en "Add Configuration" (arriba a la derecha)
   - Click en "+" → "Application"

2. **Configurar los detalles:**
   - Name: `AlkeWallet`
   - Main class: `com.alkemy.wallet.Main`
     - Puedes usar el botón "..." para buscarla
   - JRE: Seleccionar JDK 21
   - Working directory: Debería ser la raíz del proyecto

3. **Click en "Apply" y luego "OK"**

## ▶️ Ejecutar el Proyecto

### Opción 1: Usando la clase Main

1. Abrir `src/main/java/com/alkemy/wallet/Main.java`
2. Click derecho en el archivo
3. Seleccionar "Run 'Main.main()'"
4. O presionar `Shift+F10` (Windows/Linux) o `⌃+R` (macOS)

### Opción 2: Usando Run Configuration

1. Seleccionar "AlkeWallet" en el dropdown de configuraciones (arriba a la derecha)
2. Click en el botón verde "Run" (▶️)
3. O presionar `Shift+F10`

### Opción 3: Usando Maven

1. Abrir el panel de Maven (View → Tool Windows → Maven)
2. Expandir AlkeWallet → Plugins → exec
3. Double-click en `exec:java`

## 🧪 Ejecutar Pruebas Unitarias

### Opción 1: Ejecutar todas las pruebas

1. **Click derecho en la carpeta `test`:**
   - Navegar a `src/test/java`
   - Click derecho en la carpeta
   - Seleccionar "Run 'All Tests'"

2. **Ver resultados:**
   - Se abrirá la ventana de ejecución de pruebas
   - Verás un resumen de todas las pruebas ejecutadas
   - Verde = Todas pasaron
   - Rojo = Alguna falló

### Opción 2: Ejecutar pruebas específicas

1. **Abrir una clase de prueba:**
   - Por ejemplo: `CuentaImplTest.java`

2. **Ejecutar toda la clase:**
   - Click derecho en la clase
   - Seleccionar "Run 'CuentaImplTest'"

3. **Ejecutar un test específico:**
   - Click en el icono verde al lado del método `@Test`
   - O click derecho en el método → "Run 'nombre del test'"

### Opción 3: Usar Maven para pruebas

1. Abrir panel Maven
2. Expandir Lifecycle
3. Double-click en `test`

## 🛠️ Configuraciones Adicionales Recomendadas

### Habilitar Auto-Import para Maven

1. File → Settings → Build, Execution, Deployment → Build Tools → Maven → Importing
2. Marcar: "Import Maven projects automatically"
3. Click en "Apply"

### Configurar Encoding UTF-8

1. File → Settings → Editor → File Encodings
2. Configurar todo como "UTF-8":
   - Project Encoding: UTF-8
   - Default encoding for properties files: UTF-8

### Habilitar Annotations Processing (opcional)

1. File → Settings → Build, Execution, Deployment → Compiler → Annotation Processors
2. Marcar: "Enable annotation processing"

### Configurar Code Style para Java

1. File → Settings → Editor → Code Style → Java
2. En "Scheme": Seleccionar "Project" o "Default"
3. Configurar según tus preferencias

## 📊 Ver Estructura del Proyecto

1. **Abrir Project View:**
   - View → Tool Windows → Project
   - O presionar `Alt+1`

2. **Cambiar vista:**
   - Click en el dropdown arriba del árbol del proyecto
   - Seleccionar "Project" o "Packages" según prefieras

## 🔍 Uso de Herramientas de IntelliJ

### Maven Tool Window

- View → Tool Windows → Maven
- Permite:
  - Ejecutar goals de Maven
  - Ver dependencias
  - Recargar proyecto

### Terminal Integrada

- View → Tool Windows → Terminal
- O presionar `Alt+F12`
- Permite ejecutar comandos Maven:
  ```bash
  mvn clean compile
  mvn test
  mvn clean package
  ```

### Structure View

- View → Tool Windows → Structure
- O presionar `Alt+7`
- Muestra la estructura de la clase actual

## ⚙️ Solución de Problemas Comunes

### Problema: "Cannot resolve symbol" para clases del proyecto

**Solución:**
1. File → Invalidate Caches / Restart
2. Seleccionar "Invalidate and Restart"

### Problema: Maven no descarga dependencias

**Solución:**
1. Click derecho en `pom.xml`
2. Maven → Reload Project
3. O desde el panel Maven: Click en 🔄 "Reload All Maven Projects"

### Problema: JDK no se encuentra

**Solución:**
1. File → Project Structure → Project
2. SDK: Click en "Edit"
3. "+" → "Add JDK"
4. Navegar a la ubicación del JDK 21

### Problema: Pruebas no se ejecutan

**Solución:**
1. Verificar que la carpeta `test` esté marcada como "Test Sources"
2. File → Project Structure → Modules → Sources
3. Click derecho en `src/test/java` → "Mark Directory as" → "Test Sources Root"

### Problema: Encoding incorrecto (caracteres extraños)

**Solución:**
1. File → Settings → Editor → File Encodings
2. Configurar todo como UTF-8
3. Recargar archivos afectados

## 📦 Generar JAR Ejecutable

### Opción 1: Usando Maven

1. **Abrir Terminal en IntelliJ:**
   - Alt+F12

2. **Ejecutar comando:**
   ```bash
   mvn clean package
   ```

3. **Encontrar el JAR:**
   - Se generará en `target/alke-wallet-1.0.0.jar`

### Opción 2: Usando IntelliJ Build Artifacts

1. **Configurar Artifact:**
   - File → Project Structure → Artifacts
   - "+" → JAR → From modules with dependencies
   - Main Class: `com.alkemy.wallet.Main`
   - OK

2. **Build:**
   - Build → Build Artifacts → Build
   - El JAR se generará en `out/artifacts/`

## 🎨 Atajos de Teclado Útiles

### Navegación
- `Ctrl+N`: Buscar clase
- `Ctrl+Shift+N`: Buscar archivo
- `Alt+F7`: Buscar usos
- `Ctrl+B`: Ir a declaración

### Edición
- `Ctrl+Space`: Autocompletar
- `Ctrl+Shift+Space`: Autocompletar inteligente
- `Ctrl+Alt+L`: Formatear código
- `Ctrl+/`: Comentar/descomentar línea

### Ejecución
- `Shift+F10`: Ejecutar
- `Shift+F9`: Debug
- `Ctrl+Shift+F10`: Ejecutar contexto actual

### Refactoring
- `Shift+F6`: Renombrar
- `Ctrl+Alt+M`: Extraer método
- `Ctrl+Alt+V`: Extraer variable

## 📚 Recursos Adicionales

- [IntelliJ IDEA Documentación](https://www.jetbrains.com/help/idea/)
- [Java 21 Documentation](https://docs.oracle.com/en/java/javase/21/)
- [Maven in 5 Minutes](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)

---

¡Listo! Ahora tienes todo configurado para desarrollar y ejecutar el proyecto Alke Wallet en IntelliJ IDEA con JDK 21. 🚀
