# Plugin IntelliJ - Sonido Error Lego

Plugin para IntelliJ IDEA que reproduce un sonido cuando la ejecución de código falla.

## Características

- ✅ Detecta automáticamente errores en la ejecución de código
- ✅ Reproduce un sonido de error cuando el código no funciona
- ✅ Funciona con cualquier lenguaje soportado por IntelliJ
- ✅ Si no encuentra el archivo de sonido personalizado, usa un beep del sistema

## Instalación

### Opción 1: Construir desde el código fuente

1. Clona o descargas este proyecto
2. Abre el proyecto en IntelliJ IDEA
3. Ejecuta: `./gradlew build` (Windows: `gradlew.bat build`)
4. El plugin se crea en: `build/distributions/`
5. Ve a Settings → Plugins → Install Plugin from Disk
6. Selecciona el archivo `.zip` creado
7. Reinicia IntelliJ

### Opción 2: Ejecutar en modo desarrollo

1. Abre el proyecto en IntelliJ IDEA
2. Ve a Run → Edit Configurations
3. Añade una nueva "Gradle" configuration con task: `runIde`
4. Ejecuta para abrir una instancia de prueba de IntelliJ con el plugin

## Cómo funciona

El plugin:

1. Se registra como listener global de ejecución
2. Monitorea cada vez que ejecutas código
3. Si el código termina con un código de error (distinto de 0), reproduce un sonido
4. El sonido se reproduce en un hilo separado para no bloquear la UI

## Configuración del sonido personalizado

Para usar tu propio archivo de sonido:

1. Coloca tu archivo `.wav` en: `src/main/resources/sounds/error.wav`
2. Reconstruye el plugin
3. El plugin usará tu sonido personalizado

## Requisitos

- IntelliJ IDEA 2023.1 o superior
- Java 17 o superior
- Gradle (incluido con el proyecto)

## Troubleshooting

- **Si no escuchas el sonido**: Verifica que tu volumen de sistema esté activo
- **Plugin no se carga**: Verifica que está habilitado en Settings → Plugins
- **Errores de compilación**: Asegúrate de que tienes Java 17+ instalado

## Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.
