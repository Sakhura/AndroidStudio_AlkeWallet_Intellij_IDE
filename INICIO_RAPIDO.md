# 🚀 Guía de Inicio Rápido - Alke Wallet

## ⚡ Empezar en 5 Minutos

### 📥 Paso 1: Descargar el Proyecto

Descarga el archivo `AlkeWallet.zip` y extráelo en tu computadora.

### 🛠️ Paso 2: Verificar Requisitos

Asegúrate de tener instalado:
- ✅ JDK 21 ([Descargar aquí](https://www.oracle.com/java/technologies/downloads/#java21))
- ✅ IntelliJ IDEA ([Descargar aquí](https://www.jetbrains.com/idea/download/))

### 📂 Paso 3: Abrir en IntelliJ IDEA

1. Abre IntelliJ IDEA
2. Click en **"Open"**
3. Selecciona la carpeta `AlkeWallet`
4. Espera a que IntelliJ importe las dependencias de Maven (puede tardar 1-2 minutos)

### ⚙️ Paso 4: Configurar JDK 21

1. Ve a **File → Project Structure** (o `Ctrl+Alt+Shift+S`)
2. En **Project**:
   - SDK: Selecciona JDK 21
   - Language Level: Selecciona 21
3. Click en **OK**

### ▶️ Paso 5: Ejecutar el Proyecto

1. Abre `src/main/java/com/alkemy/wallet/Main.java`
2. Click derecho en el archivo
3. Selecciona **"Run 'Main.main()'"**
4. ¡Listo! La aplicación se ejecutará en la consola

### 🧪 Paso 6: Ejecutar las Pruebas

1. Click derecho en la carpeta `src/test/java`
2. Selecciona **"Run 'All Tests'"**
3. Verás que las 29 pruebas pasan exitosamente ✅

---

## 📖 Uso Básico de la Aplicación

### Crear una Cuenta

```
Seleccione una opción: 1
Ingrese su nombre: Tu Nombre
Seleccione el tipo de moneda:
1. Peso Chileno (CLP)
Opción: 1
```

### Depositar Dinero

```
Seleccione una opción: 3
Ingrese el monto a depositar: 10000
```

### Ver Saldo

```
Seleccione una opción: 2
```

### Convertir Moneda

```
Seleccione una opción: 5
Seleccione la moneda destino:
2. Dólar (USD)
Opción: 2
```

---

## 🎯 Estructura del Proyecto

```
AlkeWallet/
├── src/main/java/          # Código fuente
│   └── com/alkemy/wallet/
│       ├── Main.java       # Aplicación principal
│       ├── model/          # Clases de modelo
│       ├── service/        # Servicios de negocio
│       └── util/           # Utilidades
├── src/test/java/          # Pruebas unitarias
├── pom.xml                 # Configuración Maven
└── README.md              # Documentación completa
```

---

## 📚 Documentos Incluidos

- **README.md** - Documentación completa del proyecto
- **CONFIGURACION_INTELLIJ.md** - Guía detallada de configuración
- **ARQUITECTURA.md** - Diagrama de clases y diseño
- **INFORME_PRUEBAS.md** - Reporte de pruebas unitarias

---

## 🆘 Solución de Problemas Rápida

### Problema: "Cannot resolve symbol"
**Solución:** File → Invalidate Caches / Restart

### Problema: Maven no descarga dependencias
**Solución:** Click derecho en `pom.xml` → Maven → Reload Project

### Problema: JDK no configurado
**Solución:** File → Project Structure → Project → SDK: Seleccionar JDK 21

---

## 📦 Crear JAR Ejecutable

```bash
mvn clean package
```

El JAR se generará en `target/alke-wallet-1.0.0.jar`

Para ejecutarlo:
```bash
java -jar target/alke-wallet-1.0.0.jar
```

---

## ✅ Checklist de Verificación

- [ ] JDK 21 instalado
- [ ] IntelliJ IDEA instalado
- [ ] Proyecto abierto en IntelliJ
- [ ] Maven importó las dependencias
- [ ] JDK 21 configurado en Project Structure
- [ ] Aplicación ejecuta correctamente
- [ ] Todas las pruebas pasan (29/29)

---

## 🎓 Funcionalidades Implementadas

✅ Crear cuenta de wallet  
✅ Depositar dinero  
✅ Retirar dinero  
✅ Ver saldo  
✅ Convertir entre monedas (CLP, USD, EUR)  
✅ Validaciones de seguridad  
✅ Manejo de excepciones  
✅ 29 pruebas unitarias con JUnit 5  

---

## 🤝 Necesitas Ayuda?

1. **Configuración:** Lee `CONFIGURACION_INTELLIJ.md`
2. **Arquitectura:** Lee `ARQUITECTURA.md`
3. **Pruebas:** Lee `INFORME_PRUEBAS.md`
4. **General:** Lee `README.md`

---

## 🎉 ¡Ya estás listo!

Ahora tienes una billetera digital completamente funcional con:
- Programación Orientada a Objetos
- Uso de Interfaces
- Pruebas Unitarias completas
- Validaciones de seguridad
- Documentación profesional

**¡Éxito con tu proyecto! 💰🚀**
