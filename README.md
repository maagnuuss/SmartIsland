<p align="center">
  <img src="assets/logo.png" width="108" height="108" alt="Logotipo de Smart Island" />
</p>

<h1 align="center">Smart Island</h1>

<p align="center">
  <strong>Una isla dinámica ligera para Android, centrada en la privacidad, que muestra notificaciones, contenido multimedia, llamadas y mucho más alrededor de la cámara frontal.</strong>
</p>

<p align="center">
  <a href="https://github.com/agupta07505/SmartIsland/releases">
    <img src="https://img.shields.io/github/v/release/agupta07505/SmartIsland?style=for-the-badge&color=6366f1&labelColor=1e1e2e&logo=github&logoColor=white" alt="Última versión original" />
  </a>
  <img src="https://img.shields.io/badge/Platform-Android%208.0%2B-3DDC84?style=for-the-badge&labelColor=1e1e2e&logo=android&logoColor=white" alt="Android 8.0+" />
  <img src="https://img.shields.io/badge/License-GNU%20GPLv3-3b82f6?style=for-the-badge&labelColor=1e1e2e&logo=gnu&logoColor=white" alt="GNU GPLv3" />
  <a href="https://github.com/agupta07505/SmartIsland/actions/workflows/build.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/agupta07505/SmartIsland/build.yml?branch=main&style=for-the-badge&labelColor=1e1e2e&label=CI&color=10b981&logo=githubactions&logoColor=white" alt="Estado de compilación del proyecto original" />
  </a>
  <a href="https://telegram.me/SmartIslandApp" target="_blank">
    <img src="https://img.shields.io/badge/Telegram-Community-2CA5E0?style=for-the-badge&labelColor=1e1e2e&logo=telegram&logoColor=white" alt="Comunidad de Telegram" />
  </a>
  <a href="https://www.virustotal.com/gui/file/c07da408e7fa3e3fdeb25ec6415af07f1d56eff099840221138e9364c6065102/details" target="_blank">
    <img src="https://img.shields.io/badge/VirusTotal-Verified%20Clean-007ACC?style=for-the-badge&labelColor=1e1e2e&logo=virustotal&logoColor=white" alt="Análisis de la versión original en VirusTotal" />
  </a>
</p>

<p align="center">
  <a href="#qué-es">Qué es</a> &bull;
  <a href="#funciones">Funciones</a> &bull;
  <a href="#capturas-de-pantalla">Capturas</a> &bull;
  <a href="#privacidad-y-permisos">Privacidad</a> &bull;
  <a href="#compilar-desde-el-código-fuente">Compilar</a> &bull;
  <a href="#comunidad">Comunidad</a>
</p>

---

## Qué es

Smart Island coloca una pequeña cápsula alrededor de la cámara frontal o en la barra de estado. Allí aparecen notificaciones, música, llamadas, carga, temporizadores y navegación; al tocarla, cada actividad se abre en una tarjeta. Cuando no hay actividades, el reloj, el tiempo, la velocidad de red o la próxima alarma pueden alternarse en ese mismo espacio.

Todo ocurre en el dispositivo. No requiere cuenta, no incluye analítica y no depende de la nube.

> Esta es una copia de desarrollo de Smart Island. La compilación se realiza localmente, sin GitHub Actions. Los enlaces a versiones, comunidad y análisis de seguridad corresponden al proyecto original, no certifican nuestras compilaciones.

---

## Funciones

### Notificaciones y actividades en directo

Las notificaciones aparecen como una cápsula pequeña que se abre en una tarjeta con el icono de la aplicación, el mensaje y los botones de acción. Puedes **responder desde la propia isla**; un borrador se conserva si una llamada u otra actividad pasa a primer plano. Los avisos de la misma aplicación se **agrupan en una tarjeta** con una burbuja para alternar entre ellos. Las imágenes de las notificaciones se amplían por etapas, desde la vista previa hasta el tamaño completo.

También detecta y muestra:

- **Música**, con portada, barra de progreso ondulada y controles de reproducción.
- **Llamadas**, incluidas las de **WhatsApp, Telegram y otras aplicaciones VoIP**, con contador de duración.
- **Temporizadores y cronómetros** de las aplicaciones Reloj de Google, Samsung, Xiaomi, Oppo y Huawei, con pausa, reanudación y vueltas.
- **Navegación**, con el próximo giro, distancia restante y hora estimada de llegada.
- **Viajes y entregas** de Uber, Swiggy, Zomato, Blinkit, Rapido y Ola.
- **Descargas, subidas, copias de seguridad, copias de archivos e instalaciones de aplicaciones**, con velocidad y tiempo restante.
- **Eventos del sistema**, como carga, batería baja, ahorro de batería, Wi-Fi, VPN, Bluetooth (incluida la **batería de los auriculares**), USB, auriculares, zona Wi-Fi, linterna y grabación de pantalla o audio.

Hay unos **30 eventos**, cada uno con su propio interruptor. La orientación vertical y horizontal se configura por separado.

### Widgets en reposo

Cuando no hay actividades, la isla alterna entre los widgets que elijas: **reloj, fecha, tiempo, viento, batería, próxima alarma, velocidad de red, contador de no leídos y No molestar**. Toca cualquiera para ver más detalles. El widget de fecha muestra el **próximo evento del calendario**; el del tiempo puede indicar probabilidad de lluvia, humedad, índice UV, calidad del aire, amanecer, atardecer y previsión de las próximas horas.

- La cápsula realiza una pequeña animación **a cada hora en punto**; amanecer, mediodía, atardecer y medianoche tienen su propio símbolo.
- El **tiempo** utiliza tu ubicación o una ciudad elegida, Open-Meteo por defecto u otro servicio compatible.
- La **velocidad de red** solo aparece por encima del umbral elegido, puede limitarse a Wi-Fi o datos móviles y registra el **consumo diario**.
- Puedes ocultar o mostrar widgets **durante el horario laboral, por la noche o mientras cargas el teléfono**, reordenarlos y **fijar uno en primer lugar**.
- La animación horaria puede ser suave o representarse en un pequeño **panel LED** rojo, ámbar, verde o blanco.

### Animación de desbloqueo

Al desbloquear el teléfono, se reproduce una **animación de reconocimiento facial** alrededor de la cámara, con una **variante de huella digital** para desbloqueos mediante huella y bloqueos de aplicaciones. Esta función sigue en desarrollo por etapas.

### Gestos

La cápsula contraída admite **deslizamientos en las cuatro direcciones** para cambiar de canción, alternar notificaciones o eliminarlas sin abrirla. En una tarjeta expandida puedes tocar para abrir la aplicación, deslizar hacia arriba para descartarla, **mantener pulsado y deslizar hacia arriba para borrarlas todas**, o deslizar hacia abajo para abrir una **ventana flotante** o el panel de notificaciones. Cada gesto se puede reasignar o desactivar; la sensibilidad y la intensidad de la vibración son ajustables. Incluye una guía de gestos con una zona de pruebas.

### Acceso rápido

Desde la isla puedes abrir un lanzador con **aplicaciones fijadas, recientes y una cuadrícula de herramientas**. Incluye Wi-Fi, Bluetooth, zona Wi-Fi, modo avión, modo oscuro, linterna, calculadora, temporizador, cronómetro, captura de pantalla, grabación de pantalla y voz, cámara y limpieza de caché, además de **widgets de aplicaciones redimensionables**. Las ventanas flotantes utilizan el modo de ventanas libres de Android o **LMO Freeform** si la ROM lo admite.

### Apariencia y diseño

La aplicación utiliza **Material 3**, por lo que ajustes, interruptores y diálogos siguen el diseño de Android. Los colores pueden adaptarse al fondo de pantalla con **Material You** desde Android 12.

- **Tamaño, posición y radio de las esquinas** configurables por separado para orientación vertical y horizontal, con diseños preestablecidos para cámara centrada, en esquina, isla ancha o cápsula compacta.
- Un **modo de muesca anclada al borde superior** y una burbuja secundaria a izquierda o derecha.
- **Colores y opacidad personalizados**, **fuentes personalizadas** (TTF u OTF), o combinación de hasta tres fuentes según su grosor.
- Preajustes de **velocidad de animación** y un **laboratorio de orientación horizontal** para previsualizar la rotación.
- **Búsqueda de ajustes** y **copia de seguridad y restauración** mediante un archivo.

### Control de notificaciones

- **Intervalo entre avisos** para aplicaciones que envían muchas notificaciones seguidas; se ignoran los avisos de sincronización en segundo plano.
- Respeta **No molestar** y los modos de Android.
- **Reglas por aplicación** para mostrar, silenciar u ocultar y una **lista de exclusiones** para desactivar la isla en juegos o vídeos.
- **Preajustes de pantalla de bloqueo**: todo, solo mensajes, solo llamadas o desactivado.
- **Indicadores de privacidad** de cámara, micrófono, ubicación y pantalla compartida, como los de Android; al tocar se muestra qué aplicación los utiliza.
- **Historial local de notificaciones**, con búsqueda, que nunca sale del teléfono.

### Mantener el servicio activo

**Shizuku** puede configurar permisos especiales con un toque. Hay recomendaciones para **Xiaomi, Samsung, OnePlus, Oppo, Huawei, Vivo, Asus y Nubia** para evitar que el sistema detenga el servicio. Un perfil de referencia ayuda a mantener la fluidez. Toca siete veces la versión para habilitar el **modo de desarrollador**, con diagnósticos y exportación de registros.

### Idiomas

Smart Island está traducida al **español, japonés, portugués de Brasil y chino simplificado**, además del inglés.

Las traducciones están en `app/src/main/res/values-<idioma>/`. Para colaborar en otro idioma o mejorar textos existentes, consulta [CONTRIBUTING.md](CONTRIBUTING.md). El proyecto original incluye una herramienta de traducción automatizada basada en LibreTranslate: [scripts/translate_strings.py](scripts/translate_strings.py).

---

## Capturas de pantalla

<p align="center">
  <img src="assets/screenshots/01_home_event_controls.jpg" width="31%" alt="Inicio y controles por evento" />
  <img src="assets/screenshots/02_layout_appearance_controls.jpg" width="31%" alt="Diseño y apariencia" />
  <img src="assets/screenshots/03_media_player_idle_widgets.jpg" width="31%" alt="Reproductor multimedia y widgets en reposo" />
</p>

<p align="center">
  <img src="assets/screenshots/04_demo_lab_live_overlays.jpg" width="31%" alt="Laboratorio de pruebas y tarjetas en directo" />
  <img src="assets/screenshots/05_settings_overview.jpg" width="31%" alt="Ajustes y personalización" />
  <img src="assets/screenshots/06_gesture_guide_playground.jpg" width="31%" alt="Guía y zona de pruebas de gestos" />
</p>

---

## Privacidad y permisos

Smart Island solicita los permisos necesarios para sus funciones:

- **Superposición y acceso a notificaciones** para dibujar la isla y leer avisos, contenido multimedia y temporizadores.
- **Servicio en primer plano y ajustes de optimización de batería** para que Android mantenga el servicio activo.
- **Acceso de uso y Shizuku** (opcionales) para la configuración rápida y la identificación de las aplicaciones asociadas a los indicadores de privacidad.
- **Calendario, ubicación y Bluetooth** solo para los widgets correspondientes: próximo evento, tiempo y batería de auriculares.
- **Internet** para las consultas del tiempo y la comprobación de actualizaciones que decidas ejecutar. Según el proyecto original, el contenido de las notificaciones no sale del dispositivo.

Más información en [PRIVACY.md](PRIVACY.md) y [SECURITY.md](SECURITY.md). Puedes consultar el análisis de una compilación original en [VirusTotal](https://www.virustotal.com/gui/file/c07da408e7fa3e3fdeb25ec6415af07f1d56eff099840221138e9364c6065102/details) o las compilaciones públicas del proyecto original.

---

## Compilar desde el código fuente

Se necesita el SDK de Android (API 26 a 36, compilación API 36), JDK 17 y el Gradle Wrapper incluido.

```bash
git clone https://github.com/maagnuuss/SmartIsland.git
cd SmartIsland
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

En Windows utiliza `gradlew.bat`. Para actualizar, compilar e instalar desde el repositorio local, ejecuta [Actualizar-y-probar.bat](Actualizar-y-probar.bat) con el teléfono conectado por USB y la depuración USB autorizada. El APK de depuración mantiene un nombre fijo y se sustituye al compilar. No se necesita GitHub Actions.

Las pruebas y el análisis estático se ejecutan con `./gradlew testDebugUnitTest lintDebug`.

El proyecto está escrito en Kotlin, con Jetpack Compose y Material 3. Utiliza Hilt para la inyección de dependencias, DataStore para los ajustes y SQLite para el historial.

---

## Comunidad

La comunidad original está en [Telegram](https://telegram.me/SmartIslandApp). Los planes están en [ROADMAP.md](ROADMAP.md), el historial en [CHANGELOG.md](CHANGELOG.md) y las contribuciones son bienvenidas: consulta [CONTRIBUTING.md](CONTRIBUTING.md) y el [código de conducta](CODE_OF_CONDUCT.md).

---

## Licencia

Smart Island se distribuye bajo la [Licencia Pública General de GNU v3.0](LICENSE).  
Copyright (C) 2026 **Animesh Gupta**.

Esta copia contiene modificaciones de traducción y herramientas de desarrollo local realizadas el 27 de noviembre de 2026.
