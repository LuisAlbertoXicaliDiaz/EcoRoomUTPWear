# EcoRoom UTP Wear

Aplicación Android de **control inteligente de un aula** con enfoque en el ahorro de energía. Simula el manejo de luces, ventilación, puerta y temperatura de un salón, y muestra en tiempo real el consumo eléctrico estimado. Su interfaz compacta está pensada para pantallas pequeñas, como la de un reloj inteligente.

## Funcionalidades

| Botón | Acción |
|-------|--------|
| 💡 Luces | Enciende o apaga las luces del aula (+35 W) |
| 🌀 Ventilador | Activa o apaga la ventilación (+45 W) |
| 🌡 Revisar temperatura | Simula una lectura entre 20 °C y 35 °C; a partir de 30 °C avisa de temperatura alta (texto en rojo) |
| ⚡ Ver consumo | Muestra el consumo eléctrico actual |
| 🍃 Modo ahorro | Apaga luces y ventilación y reduce el consumo base (−5 W) |
| 🚪 Puerta | Abre o cierra la puerta (+5 W) |
| ↻ Reiniciar aula | Regresa todo al estado inicial (24 °C, todo apagado) |

El panel muestra siempre el estado de luces, ventilación, modo ahorro y puerta, además de la temperatura y el consumo. El consumo base del aula es de 10 W.

## Tecnologías

- Kotlin
- Android SDK: `minSdk 30`, `targetSdk 36`
- Android Gradle Plugin 9.2.1 y Gradle 9.4.1
- Vistas XML (`ScrollView` + `LinearLayout`) con fondos en degradado creados por código (`GradientDrawable`)
- AndroidX (AppCompat, Core KTX, Activity KTX, ConstraintLayout) y Material Components

## Estructura

```
app/src/main/
├── java/com/example/ecoroomutpwear/MainActivity.kt   # Lógica del panel y cálculo de consumo
├── res/layout/activity_main.xml                      # Interfaz del panel
└── AndroidManifest.xml
```

## Cómo ejecutarlo

1. Clona el repositorio:
   ```bash
   git clone https://github.com/LuisAlbertoXicaliDiaz/EcoRoomUTPWear.git
   ```
2. Ábrelo en Android Studio y espera a que termine la sincronización de Gradle.
3. Ejecútalo en un emulador o dispositivo con Android 11 (API 30) o superior.

Desde la terminal también puedes compilar el APK de depuración:

```bash
./gradlew assembleDebug
```

## Autor

[LuisAlbertoXicaliDiaz](https://github.com/LuisAlbertoXicaliDiaz) · UTP
