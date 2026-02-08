# 💰 Alke Wallet - Billetera Digital

![Java](https://img.shields.io/badge/Java-21-orange)
![JUnit](https://img.shields.io/badge/JUnit-5.10.1-green)
![Maven](https://img.shields.io/badge/Maven-3.9+-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 📋 Descripción

**Alke Wallet** es una aplicación de billetera digital desarrollada en Java que permite a los usuarios gestionar sus activos financieros de manera segura y conveniente. La aplicación implementa principios de Programación Orientada a Objetos (POO) y sigue las mejores prácticas de desarrollo de software.

### 🎯 Características Principales

- ✅ Crear y administrar cuentas de usuario
- 💵 Consultar saldo disponible en tiempo real
- 📥 Depositar dinero a la cuenta
- 📤 Retirar dinero de la cuenta
- 💱 Convertir saldo entre diferentes monedas (CLP, USD, EUR)
- 🔒 Validaciones de seguridad para todas las operaciones
- ✅ Pruebas unitarias completas con JUnit 5

## 🛠️ Tecnologías Utilizadas

- **Java 21**: Lenguaje de programación principal
- **Maven**: Gestión de dependencias y construcción del proyecto
- **JUnit 5**: Framework para pruebas unitarias
- **IntelliJ IDEA**: IDE recomendado (compatible con cualquier IDE Java)

## 📁 Estructura del Proyecto

```
AlkeWallet/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/alkemy/wallet/
│   │           ├── Main.java                    # Clase principal
│   │           ├── model/
│   │           │   ├── Cuenta.java              # Interfaz Cuenta
│   │           │   └── CuentaImpl.java          # Implementación de Cuenta
│   │           ├── service/
│   │           │   └── ConversionMoneda.java    # Servicio de conversión
│   │           └── util/
│   │               └── TipoMoneda.java          # Enum de monedas
│   └── test/
│       └── java/
│           └── com/alkemy/wallet/
│               ├── model/
│               │   └── CuentaImplTest.java      # Tests de Cuenta
│               └── service/
│                   └── ConversionMonedaTest.java # Tests de Conversión
├── pom.xml                                       # Configuración Maven
└── README.md                                     # Este archivo
```

## 🚀 Instalación y Configuración

### Prerrequisitos

- Java Development Kit (JDK) 21 o superior
- Maven 3.9 o superior
- IntelliJ IDEA (recomendado) o cualquier IDE Java

### Instalación en IntelliJ IDEA

1. **Clonar o descargar el proyecto**
   ```bash
   git clone <url-del-repositorio>
   ```

2. **Abrir el proyecto en IntelliJ IDEA**
   - File → Open → Seleccionar la carpeta `AlkeWallet`
   - IntelliJ detectará automáticamente que es un proyecto Maven

3. **Configurar JDK 21**
   - File → Project Structure → Project
   - SDK: Seleccionar JDK 21
   - Language Level: 21

4. **Importar dependencias de Maven**
   - IntelliJ debería importar automáticamente las dependencias
   - Si no: Click derecho en `pom.xml` → Maven → Reload Project

5. **Compilar el proyecto**
   ```bash
   mvn clean compile
   ```

## ▶️ Cómo Ejecutar

### Desde IntelliJ IDEA

1. Abrir la clase `Main.java`
2. Click derecho → Run 'Main.main()'
3. La aplicación se ejecutará en la consola

### Desde la Terminal

```bash
# Compilar el proyecto
mvn clean package

# Ejecutar la aplicación
java -jar target/alke-wallet-1.0.0.jar
```

O directamente con Maven:

```bash
mvn clean compile exec:java -Dexec.mainClass="com.alkemy.wallet.Main"
```

## 🧪 Ejecutar Pruebas Unitarias

### Desde IntelliJ IDEA

1. Click derecho en la carpeta `test` → Run 'All Tests'
2. Ver resultados en la ventana de ejecución

### Desde la Terminal

```bash
# Ejecutar todas las pruebas
mvn test

# Ejecutar pruebas con reporte detallado
mvn clean test
```

## 📖 Uso de la Aplicación

### Menú Principal

Al ejecutar la aplicación, verás el siguiente menú:

```
╔════════════════════════════════════════╗
║          MENÚ PRINCIPAL                ║
╠════════════════════════════════════════╣
║ 1. Crear cuenta                        ║
║ 2. Ver saldo                           ║
║ 3. Depositar dinero                    ║
║ 4. Retirar dinero                      ║
║ 5. Convertir moneda                    ║
║ 6. Salir                               ║
╚════════════════════════════════════════╝
```

### Ejemplos de Uso

#### 1. Crear una cuenta
```
Seleccione una opción: 1
Ingrese su nombre: Juan Pérez
Seleccione el tipo de moneda:
1. Peso Chileno (CLP)
2. Dólar (USD)
3. Euro (EUR)
Opción: 1

✅ Cuenta creada exitosamente!
```

#### 2. Depositar dinero
```
Seleccione una opción: 3
Ingrese el monto a depositar: 50000

✅ Depósito realizado exitosamente!
Nuevo saldo: CLP ($) 50000.00
```

#### 3. Convertir moneda
```
Seleccione una opción: 5
Saldo actual: CLP ($) 50000.00

Seleccione la moneda destino:
1. Peso Chileno (CLP)
2. Dólar (USD)
3. Euro (EUR)
Opción: 2

✅ Conversión realizada exitosamente!
Saldo anterior: CLP ($) 50000.00
Nuevo saldo: USD (US$) 55.00
```

## 🏗️ Arquitectura y Diseño

### Diagrama de Clases

```
┌─────────────────┐
│   <<interface>> │
│     Cuenta      │
├─────────────────┤
│ +consultarSaldo()│
│ +depositar()    │
│ +retirar()      │
│ +getTitular()   │
│ +getMoneda()    │
│ +setMoneda()    │
│ +setSaldo()     │
└────────▲────────┘
         │
         │ implements
         │
┌────────┴────────┐
│  CuentaImpl     │
├─────────────────┤
│ -titular: String│
│ -saldo: double  │
│ -moneda: Tipo   │
├─────────────────┤
│ +CuentaImpl()   │
│ +depositar()    │
│ +retirar()      │
│ +toString()     │
└─────────────────┘

┌──────────────────┐
│  TipoMoneda      │
│   <<enum>>       │
├──────────────────┤
│ CLP              │
│ USD              │
│ EUR              │
├──────────────────┤
│ -nombre: String  │
│ -simbolo: String │
└──────────────────┘

┌──────────────────────┐
│  ConversionMoneda    │
│   <<utility>>        │
├──────────────────────┤
│ +convertir()         │
│ +obtenerTasaCambio() │
│ +mostrarTasas()      │
└──────────────────────┘
```

### Principios Aplicados

- **Encapsulamiento**: Atributos privados con métodos de acceso
- **Interfaces**: Uso de la interfaz `Cuenta` para reutilización de código
- **Separación de responsabilidades**: Clases específicas para cada funcionalidad
- **Validación de datos**: Todas las operaciones validan los datos de entrada
- **Manejo de excepciones**: Uso apropiado de excepciones para casos de error

## 📊 Cobertura de Pruebas

El proyecto incluye pruebas unitarias completas que cubren:

### CuentaImplTest (15 pruebas)
- ✅ Creación de cuentas
- ✅ Depósitos válidos e inválidos
- ✅ Retiros con y sin saldo suficiente
- ✅ Consultas de saldo
- ✅ Cambios de moneda
- ✅ Operaciones múltiples

### ConversionMonedaTest (14 pruebas)
- ✅ Conversiones entre todas las monedas
- ✅ Tasas de cambio
- ✅ Validaciones de montos
- ✅ Redondeo de decimales
- ✅ Consistencia bidireccional

**Total: 29 pruebas unitarias**

## 🎓 Requerimientos Cumplidos

✅ **Requerimientos Generales:**
- Administración de fondos (crear cuenta, ver saldo, depositar, retirar)
- Conversión de moneda entre CLP, USD y EUR

✅ **Requerimientos Técnicos:**
- Backend en Java con Programación Orientada a Objetos
- Uso de interfaces para reutilización de código
- Diagrama de clases documentado
- Pruebas unitarias con JUnit 5

✅ **Aspectos de Calidad:**
- Código legible y bien documentado
- Estructura de proyecto organizada
- Manejo apropiado de excepciones
- Validaciones de seguridad

## 👨‍💻 Autor

**Alkemy Digital**  
Proyecto desarrollado para el Módulo 2 del Bootcamp de Android

## 📄 Licencia

Este proyecto es de uso educativo y está disponible bajo la licencia MIT.

---

## 🔗 Enlaces Útiles

- [Documentación de Java 21](https://dev.java/learn/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Maven Getting Started](https://maven.apache.org/guides/getting-started/)

---

**¡Gracias por usar Alke Wallet! 💰**
# AndroidStudio_AlkeWallet_Intellij_IDE
