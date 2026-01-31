# Instrucciones de Compilación - Plugin IntelliJ "Sonido Error Lego"

## Requisitos Previos

1. **Java 17 o superior** instalado
   - Descarga desde: https://www.oracle.com/java/technologies/downloads/
   - Verifica con: `java -version`

2. **IntelliJ IDEA** (Community o Ultimate Edition)
   - Descarga desde: https://www.jetbrains.com/idea/

3. **Git** (opcional, para control de versiones)

## Pasos para Compilar

### Opción 1: Compilar el Plugin (Recomendado)

1. Abre una terminal/cmd en la carpeta del proyecto:
   ```
   cd c:\Users\danie\Desktop\plugins\inteliiJ\SonidoLegoRomperse
   ```

2. Ejecuta Gradle para compilar:
   ```
   gradlew.bat build
   ```

3. El plugin se creará en:
   ```
   build\distributions\SonidoLegoRomperse-1.0.0.zip
   ```

4. Instala en IntelliJ:
   - Abre IntelliJ
   - Ve a: Settings → Plugins → ⚙️ → Install Plugin from Disk
   - Selecciona el archivo ZIP creado
   - Reinicia IntelliJ

### Opción 2: Modo Desarrollo (Para Probar)

1. Abre el proyecto en IntelliJ IDEA:
   ```
   Archivo → Abrir → Selecciona la carpeta del proyecto
   ```

2. Espera a que IntelliJ descargue las dependencias

3. Ve a: Run → Edit Configurations → + (Nueva configuración)

4. Selecciona "Gradle" y configura:
   - Gradle project: `SonidoLegoRomperse`
   - Tasks: `runIde`

5. Haz clic en "Run" o presiona Shift+F10

6. Se abrirá una nueva instancia de IntelliJ con el plugin activo

### Opción 3: Compilar desde IntelliJ

1. Abre el proyecto en IntelliJ
2. Ve a: Build → Build Project (Ctrl+F9)
3. O Build → Build Artifacts → SonidoLegoRomperse → Build

## Verificar Instalación

1. Después de instalar el plugin:
   - Ve a: Settings → Plugins
   - Busca "Sonido Error"
   - Verifica que esté habilitado (checkbox marcado)

2. Prueba el plugin:
   - Crea un proyecto Java simple
   - Crea una clase con un error (ej: variable no declarada)
   - Intenta ejecutar: Run → Run
   - Deberías escuchar un sonido cuando falla

## Solucionar Problemas

### El plugin no aparece en Plugins
- Verifica que has reiniciado IntelliJ después de instalar
- Comprueba que está en: Settings → Plugins → Installed

### No funciona la compilación
```
Solución: Asegúrate de que Java 17+ está en el PATH
java -version
```

### El sonido no se escucha
- Verifica que tu volumen de sistema está activo
- Comprueba en Windows: Volume mixer
- Intenta desactivar y reactivar el plugin

### Error durante la compilación
```
Limpia la carpeta build:
gradlew.bat clean build
```

## Estructura del Proyecto

```
SonidoLegoRomperse/
├── src/
│   └── main/
│       ├── java/com/example/sonido/
│       │   ├── ExecutionErrorListener.java
│       │   ├── ExecutionListenerService.java
│       │   ├── GlobalExecutionListener.java
│       │   └── SoundPlayer.java
│       └── resources/
│           ├── META-INF/
│           │   └── plugin.xml
│           └── sounds/
│               └── error.wav
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## Próximos Pasos

1. Personaliza el sonido:
   - Reemplaza `error.wav` con tu archivo de sonido
   - Debe ser un archivo WAV válido

2. Cambia la ID del plugin en `plugin.xml` si lo distribuyes

3. Actualiza la versión en `build.gradle.kts` cuando hagas cambios

## Más Información

- Documentación de plugins IntelliJ: https://plugins.jetbrains.com/docs/intellij/
- Gradle: https://gradle.org/
- Java: https://www.oracle.com/java/

---
¡Listo! Tu plugin debería estar compilado e instalado. Disfruta escuchando los errores 😄
