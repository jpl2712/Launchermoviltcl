# Mi Launcher

Launcher Android propio, sin permiso de internet ni librerías de terceros.
Versión 1: pantalla de inicio (reloj, fecha, dock de 8 apps), cajón de apps
con buscador, tema oscuro minimalista.

## Cómo compilar el APK con GitHub Actions

1. Creá un repositorio nuevo en GitHub (puede ser privado) y subí todo el
   contenido de esta carpeta tal cual está.
2. Andá a la pestaña **Actions** del repo. El workflow "Build APK" corre
   solo al hacer push a `main`, o lo disparás a mano con "Run workflow".
3. Cuando termine (unos 2-3 minutos), entrá a esa ejecución y bajá el
   artifact **mi-launcher-debug** (un .zip que contiene `app-debug.apk`).

## Instalar en el teléfono

1. Pasá el APK al teléfono (cable, Drive, lo que uses).
2. Abrilo desde el administrador de archivos. Te va a pedir permitir
   "instalar apps desconocidas" para esa app puntual: aceptalo.
3. Instalalo.
4. Andá a Ajustes > Apps > Apps predeterminadas > App de inicio, y elegí
   "Mi Launcher".
5. Opcional: volvé a desactivar "instalar apps desconocidas" para el
   administrador de archivos.

## Qué hace y qué no (v1)

- Dock con las primeras 8 apps instaladas (se puede cambiar a favoritos
  elegidos a mano en la próxima versión).
- Botón "Todas las apps" abre el cajón con buscador en vivo.
- No pide ningún permiso de internet ni red: revisá el AndroidManifest.xml,
  no hay ninguna etiqueta `uses-permission` de internet.
- No hay anuncios, analytics ni librerías externas: las únicas dependencias
  son de AndroidX (Google), declaradas en `app/build.gradle.kts`.

## Próximos pasos posibles

- Sistema de temas (variar colores/fondo desde un archivo, sin recompilar).
- Favoritos elegidos a mano en el dock, en vez de las primeras 8 apps.
- Gestos (swipe up para abrir el cajón, en vez del botón).
- Widgets propios adicionales (batería, notas, etc.).
