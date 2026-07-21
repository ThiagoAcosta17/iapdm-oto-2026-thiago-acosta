# Registro de Empleados

Aplicación Android desarrollada por **Thiago Mathias Acosta Barrios** para registrar y eliminar empleados de una empresa.

## Objetivo y funcionalidades

La aplicación permite ingresar nombre completo, cargo, departamento, salario y fecha de contratación. Antes de registrar valida que todos los campos estén completos, que el salario sea numérico y mayor que cero, y que la fecha exista. Los empleados se agregan inmediatamente a la lista y se pueden eliminar individualmente.

La interfaz incluye:

- Un formulario Material 3 con un `OutlinedTextField` para cada dato.
- Mensajes de validación junto al campo correspondiente.
- Una `LazyColumn` para desplazar el formulario y la lista vertical de empleados.
- Una tarjeta por empleado con nombre destacado, botón **Eliminar** y una `LazyRow` horizontal para cargo, departamento, salario y fecha de contratación.
- Estado vacío cuando todavía no existen registros.
- Diseño centrado con ancho máximo para tablets y padding para las áreas seguras.

Los datos se mantienen en memoria durante la ejecución de la aplicación; no se utiliza base de datos ni conexión de red.

## Estructura principal

```text
app/src/main/java/com/example/registroempleados/
├── MainActivity.kt
├── model/Employee.kt
├── ui/
│   ├── EmployeeApp.kt
│   ├── components/
│   ├── state/
│   └── theme/
├── validation/EmployeeValidator.kt
└── viewmodel/EmployeeViewModel.kt
```

`Employee` es un modelo inmutable con identificador estable y todos los datos solicitados. `EmployeeViewModel` administra el formulario y una lista inmutable expuesta mediante `StateFlow`; esto permite que Compose observe los cambios y conserva el estado ante recomposiciones y rotaciones. La validación de salario y fecha está separada en `EmployeeValidator`, lo que permite probarla sin dispositivo.

La `LazyColumn` es el contenedor vertical desplazable de la pantalla: presenta primero el formulario y después cada empleado. Dentro de cada tarjeta, la `LazyRow` muestra los cuatro datos secundarios como superficies independientes y permite desplazamiento horizontal en pantallas estrechas.

## Tema y ciclo de vida

`ui/theme` contiene paletas empresariales completas para tema claro y oscuro creadas con `lightColorScheme()` y `darkColorScheme()`. El modo cambia automáticamente según el sistema con `isSystemInDarkTheme()`. El color dinámico está deshabilitado por defecto para mantener la identidad visual. `EmployeeApp.kt` incluye previews separadas para ambos modos.

`MainActivity` sobrescribe `onStart()`, `onStop()` y `onDestroy()`. Cada callback llama primero a su implementación superior y registra el nombre exacto del evento con `Log.i`, usando el tag estable `MainActivity`.

## Requisitos

- JDK 17.
- Android Studio con Android SDK Platform 35 y Build Tools compatibles.
- Un emulador o dispositivo con Android 7.0 (API 24) o superior.

El proyecto usa Gradle Wrapper, por lo que no necesita una instalación global de Gradle.

## Compilación y pruebas en macOS o Linux

Desde la raíz del proyecto:

```bash
./gradlew testDebugUnitTest
./gradlew assembleDebug
./gradlew lintDebug
```

Si el sistema perdió el permiso de ejecución del wrapper, puede restaurarse una vez con `chmod +x gradlew`.

## Compilación y pruebas en Windows

En PowerShell o CMD, desde la raíz del proyecto:

```bat
gradlew.bat testDebugUnitTest
gradlew.bat assembleDebug
gradlew.bat lintDebug
```

## Ejecución en un emulador

1. Abrir la carpeta del proyecto en Android Studio.
2. Esperar a que finalice la sincronización de Gradle.
3. Crear o seleccionar un dispositivo virtual con API 24 o superior desde **Device Manager**.
4. Presionar **Run 'app'** y seleccionar el emulador.
5. Para revisar el ciclo de vida, filtrar Logcat por el tag `MainActivity`.

También puede instalarse el APK debug generado en `app/build/outputs/apk/debug/app-debug.apk` mediante:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## Formatos de entrada

- **Salario:** número mayor que cero; acepta punto o coma como separador decimal. Ejemplos: `4500`, `4500.75` o `4500,75`.
- **Fecha de contratación:** formato `DD/MM/AAAA`. Ejemplo: `29/02/2024`. La aplicación rechaza fechas inexistentes.
