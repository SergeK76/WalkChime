[English](README.md) · [Deutsch](README.de.md) · [**Español**](README.es.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português](README.pt.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md) · [简体中文](README.zh-CN.md)

# WalkChime — el temporizador que te espera

**Fija el tiempo de descanso. Camina a tu ritmo.**

Un temporizador de intervalos gratuito para Android. Elige cuánto descansar y camina todo el tiempo que quieras. WalkChime guarda la duración del paseo e inicia el siguiente descanso cuando tocas la bandera de meta.

**[Descarga el APK más reciente](https://github.com/SergeK76/WalkChime/releases/latest)** · Android 8.0+ · unos 13 MB · sin acceso a internet, anuncios ni rastreo

## Por qué creé WalkChime

Una persona muy cercana a mí estaba aprendiendo a caminar de nuevo con muletas tras recibir una prótesis de cadera. Tenía que levantarse cada cierto tiempo, caminar un poco y volver a descansar. Sabíamos cuánto debía durar cada descanso. La duración del paseo dependía de cómo se sentía.

Busqué un temporizador que nos recordara cuándo levantarnos y esperara hasta el final del paseo. Como no encontré uno que se ajustara a esa rutina, creé el mío.

## Cómo funciona cada vuelta

| Etapa | Temporizador de intervalos fijos | WalkChime en modo paseo |
| --- | --- | --- |
| Descanso | Duración predefinida | Duración predefinida |
| Inicio del paseo | A la hora programada | La alerta se repite hasta que pulsas «Empezar paseo» |
| Duración del paseo | Predefinida | El cronómetro mide cuánto caminas |
| Siguiente descanso | Cuando se acaba el tiempo | Cuando pulsas «Terminar paseo» |

## Modo normal

Programa, por ejemplo, 30 minutos. Al terminar, la alerta se repite hasta que pulsas **OK** en la aplicación o en la notificación. En ese momento empiezan otros 30 minutos. Puedes repetir el ciclo tantas veces como quieras.

## Modo paseo

1. Activa el modo paseo en **Ajustes → Paseos**. Elige la duración del descanso e inicia el temporizador.
2. Cuando suene la alerta, pulsa **Empezar paseo**. La alerta se detiene y el cronómetro arranca. La pantalla y la notificación muestran el número de paseo del día.
3. Pulsa la bandera de meta **Terminar paseo**. WalkChime guarda el paseo e inicia el siguiente descanso de inmediato.

Puedes caminar dos minutos hoy y cinco mañana con los mismos ajustes.

## Audiolibros durante el paseo

Elige una carpeta con audiolibros, pódcasts o música. Los archivos se reproducen en orden mientras caminas. El audio se detiene al terminar el paseo. En el siguiente, el reproductor retrocede 30 segundos para que puedas retomar el hilo.

Controla el audio desde el minirreproductor, la pantalla de bloqueo o los auriculares Bluetooth. La reproducción se pausa al recibir una llamada o desconectar los auriculares. El cronómetro sigue en marcha.

## Historial de paseos

Toca el icono del gráfico para ver la hora de inicio y la duración de cada paseo. Compara el número de paseos y el tiempo total que has caminado por día, semana, mes o año.

## Cuándo usar WalkChime

* Durante la recuperación de una operación o lesión si tu médico te recomienda alternar paseos y descansos.
* Para dar paseos regulares a lo largo del día.
* Para entrenamientos y estiramientos en los que cuentas repeticiones.
* Para descansar de la pantalla mientras trabajas o estudias.

## Más funciones

* **Pausa:** pausa y reanuda el temporizador desde la aplicación o desde la notificación.
* **Configura el intervalo:** elige horas (`00–23`), minutos (`00–59`) y segundos (`00–59`) con ruedas o usa un preajuste. Mantén pulsado un preajuste para cambiar su duración. Los cuatro últimos intervalos que iniciaste aparecen debajo de los preajustes para reutilizarlos rápidamente.
* **Elige sonidos:** previsualiza sonidos del sistema para alarmas, notificaciones y llamadas, o selecciona un archivo de audio del dispositivo. Un interruptor aparte desactiva el sonido sin perder el tono elegido.
* **Vibración y flash:** activa la vibración o el flash de la cámara para las alertas. También hay una prueba de vibración.
* **Controla la pantalla:** despiértala cuando comience una alerta o mantenla encendida mientras corre el temporizador.
* **Elige aspecto y tema:** órbita 3D o cifras clásicas, tema claro u oscuro. Funciona en vertical y en horizontal. Elige entre seis paletas de colores para cada tema.
* **9 idiomas:** inglés, ruso, español, portugués, alemán, francés, chino simplificado, hindi e italiano.
* **Funciona en segundo plano:** el final de cada vuelta se programa como una alarma de Android, así la señal llega a tiempo con la pantalla apagada y en ahorro de batería. Un servicio en primer plano mantiene el temporizador y, si Android cierra la app, el temporizador se restaura.

## Privacidad

Tus datos se quedan en tu dispositivo. La aplicación funciona sin acceso a internet, registro, anuncios, suscripciones, compras integradas ni análisis de uso.

## Instalación

1. **[Descarga el APK más reciente](https://github.com/SergeK76/WalkChime/releases/latest)**
2. Abre el APK descargado. Si Android lo solicita, permite la instalación desde esa fuente.
3. Para que el temporizador funcione mejor en segundo plano, permite las notificaciones y configura el uso de batería de WalkChime como **Sin restricciones**.

## Apoya el proyecto

Dale una estrella en GitHub, comparte la aplicación o [propón una mejora o informa de un error](https://github.com/SergeK76/WalkChime/issues). Me encantaría saber cómo usas WalkChime.

## Licencia

[GPL-3.0](LICENSE)

<details>
<summary>Para desarrolladores — compilación del APK, GitHub Actions y estructura del proyecto</summary>

## Compilar el APK localmente

Necesitas JDK 17 y Android SDK Platform 34 con Build Tools 34.0.0. Puedes instalar el SDK de Android con Android Studio. La primera vez, Gradle Wrapper descargará Gradle 8.7. Si Gradle no encuentra el SDK, indica su ruta en `local.properties` en la raíz del proyecto (`sdk.dir=/ruta/a/Android/Sdk`). Git ignora este archivo local.

Ejecuta desde la raíz del proyecto:

* macOS / Linux: `./gradlew assembleDebug`
* Windows: `gradlew.bat assembleDebug`

El APK se creará en `app/build/outputs/apk/debug/app-debug.apk`.
La compilación local anterior es para desarrollo. Para crear una actualización con la misma firma que GitHub Actions, usa `prepareReleaseApk` con la clave del proyecto configurada en `~/.android/looptimer/`.
El APK firmado se guarda en `app/build/outputs/distribution/`.

## Descargar un APK desde GitHub Actions

GitHub compila automáticamente al actualizar `main`. Descarga los APK publicados en [Releases](https://github.com/SergeK76/WalkChime/releases). Para iniciar una compilación manual:

1. Abre la pestaña **Actions** y selecciona **Build Android APK**.
2. Pulsa **Run workflow**, elige la rama `main` e inicia la compilación.
3. Cuando termine correctamente, descarga el artefacto `WalkChime_<version>`. Contiene `WalkChime_<version>.apk`.
4. Extrae el archivo en tu dispositivo Android e instala el APK. Android puede pedir permiso para instalar desde esa fuente.
5. Para que el temporizador funcione mejor en segundo plano, permite las notificaciones y configura el uso de batería de WalkChime como **Sin restricciones**.

## Estructura del proyecto

* `app/src/main/java/io/github/sergek76/looptimer/` — pantalla, servicio del temporizador, ajustes y traducciones.
* `app/src/main/res/` — recursos de Android e icono de la aplicación.
* `gradle/wrapper/`, `gradlew` y `gradlew.bat` — Gradle Wrapper.
* `.github/workflows/build_apk.yml` — workflow para compilar el APK.

</details>
