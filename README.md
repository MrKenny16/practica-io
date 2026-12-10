# Práctica de Flujos de Entrada y Salida en Java (`java.io` y `java.nio.file`)

**Universidad de Sonora — Desarrollo de Sistemas III**

Implementación completa, interactiva y sin comentarios de los ejercicios guiados, la actividad integradora del sistema de generación de reportes de incidencias y el reto adicional de procesamiento por lotes con expresiones *glob* (`*.txt`).

---

## Estructura de directorios generada

```text
Entrada-salida/
├── .gitignore
├── Práctica de flujos de Entrada y Salida.md
├── README.md
├── src/
│   ├── MenuPrincipal.java
│   ├── CopiarBytes.java
│   ├── CopiarCaracteres.java
│   ├── LeerLineas.java
│   ├── ConvertirMayusculas.java
│   ├── ExplorarPath.java
│   ├── InformacionArchivo.java
│   ├── CrearDirectoriosArchivos.java
│   ├── ArchivosTemporales.java
│   └── GeneradorReporteIncidencias.java
├── datos/
│   └── mensaje.txt
├── salida/
│   ├── copia-bytes.txt
│   ├── copia-caracteres.txt
│   ├── mensaje-mayusculas.txt
│   └── reportes/
│       └── procesados/
│           └── resultado.txt
└── mesa-ayuda/
    ├── entrada/
    │   └── incidencias.txt
    ├── entrada-lote/
    │   ├── incidencias-lunes.txt
    │   ├── incidencias-martes.txt
    │   ├── incidencias-miercoles.txt
    │   ├── notas.md
    │   └── config.properties
    └── salida/
        └── reportes/
            ├── reporte-incidencias.txt
            ├── incidencias-alta.txt
            ├── reporte-consolidado.txt
            └── incidencias-alta-consolidado.txt
```

---

## Compilación y ejecución

### Compilar todo el proyecto

```bash
javac -encoding UTF-8 -d bin src/*.java
```

### Ejecutar menú interactivo unificado

```bash
java -cp bin MenuPrincipal
```

### Ejecutar cada actividad de forma independiente (interactiva)

```bash
java -cp bin CopiarBytes
java -cp bin CopiarCaracteres
java -cp bin LeerLineas
java -cp bin ConvertirMayusculas
java -cp bin ExplorarPath
java -cp bin InformacionArchivo
java -cp bin CrearDirectoriosArchivos
java -cp bin ArchivosTemporales
java -cp bin GeneradorReporteIncidencias
```

### Ejecutar `GeneradorReporteIncidencias` mediante argumento en línea de comandos

Procesar un archivo individual:

```bash
java -cp bin GeneradorReporteIncidencias mesa-ayuda/entrada/incidencias.txt
```

Procesar todos los archivos `*.txt` de una carpeta (reto adicional):

```bash
java -cp bin GeneradorReporteIncidencias mesa-ayuda/entrada-lote
```

---

## Evidencia de ejecución

### Ejercicios guiados

```text
=== Actividad 1: Copiar archivo byte por byte ===
Ruta de origen [datos/mensaje.txt]:
Ruta de destino [salida/copia-bytes.txt]:
Archivo copiado correctamente.
Total de bytes copiados: 180

=== Actividad 2: Copiar archivo por caracteres ===
Ruta de origen [datos/mensaje.txt]:
Ruta de destino [salida/copia-caracteres.txt]:
Archivo copiado por caracteres correctamente.
Total de caracteres copiados: 178

=== Actividad 3: Leer archivo línea por línea ===
01: Universidad de Sonora
02: Desarrollo de Sistemas III
03: Práctica de entrada y salida en Java
04:
05: Java proporciona diferentes mecanismos para trabajar
06: con archivos y flujos de información.
Total de líneas leídas: 6

=== Actividad 4: Transformar texto con flujos con búfer ===
Archivo transformado correctamente en: salida/mensaje-mayusculas.txt
Líneas procesadas: 6

=== Actividad 5: Examinar un Path ===
Ruta: datos\mensaje.txt
Archivo: mensaje.txt
Padre: datos
Número de elementos: 2
Es absoluta: false
Ruta absoluta: ...\datos\mensaje.txt

=== Actividad 6: Inspeccionar un archivo ===
Existe: true
Es archivo: true
Es directorio: false
Se puede leer: true
Tamaño: 180 bytes
Última modificación: 2026-12-10T01:35:25.4906201Z
```

### Actividad integradora (`GeneradorReporteIncidencias`)

Ejecución con `mesa-ayuda/entrada/incidencias.txt`:

```text
--- Información del archivo ---
Nombre: incidencias.txt
Ruta absoluta: ...\mesa-ayuda\entrada\incidencias.txt
Tamaño: 252 bytes
Última modificación: 2026-12-10T01:35:25.5057009Z
Reporte generado en: ...\mesa-ayuda\salida\reportes\reporte-incidencias.txt
Incidencias de alta prioridad en: ...\mesa-ayuda\salida\reportes\incidencias-alta.txt
```

Contenido generado en `mesa-ayuda/salida/reportes/reporte-incidencias.txt`:

```text
REPORTE DE INCIDENCIAS
======================

Archivo procesado: incidencias.txt

Total de incidencias: 6

Prioridad ALTA: 3
Prioridad MEDIA: 2
Prioridad BAJA: 1

INCIDENCIAS DE ALTA PRIORIDAD
--

INC-002 - Servidor de correo no responde
INC-004 - Usuario no puede iniciar sesión
INC-006 - Falla del servidor de archivos
```

Contenido generado en `mesa-ayuda/salida/reportes/incidencias-alta.txt`:

```text
INC-002|Servidor de correo no responde|ALTA
INC-004|Usuario no puede iniciar sesión|ALTA
INC-006|Falla del servidor de archivos|ALTA
```

### Reto adicional (procesamiento por patrón `*.txt`)

Al procesar `mesa-ayuda/entrada-lote` (que contiene `incidencias-lunes.txt`, `incidencias-martes.txt`, `incidencias-miercoles.txt`, `notas.md` y `config.properties`), únicamente se procesan los 3 archivos `.txt` y se genera `reporte-consolidado.txt` junto con `incidencias-alta-consolidado.txt`.

---

## Respuestas a las actividades y preguntas de la práctica

### Parte I — Preguntas sobre `InputStream` y `OutputStream`

1. **¿Por qué `read()` devuelve un `int`?**
   Porque un byte leído puede tomar cualquier valor entre `0` y `255` (256 valores posibles) y se necesita un valor adicional fuera de ese rango (`-1`) para indicar el fin del flujo (EOF). Un `byte` en Java solo cubre de `-128` a `127`, lo que provocaría ambigüedad.
2. **¿Qué significa `-1`?**
   Indica que se ha alcanzado el final del archivo o flujo de entrada (*End Of File*, EOF) y ya no hay más datos por leer.
3. **¿Qué representa la variable `dato`?**
   Representa el valor numérico del siguiente byte leído del flujo (en el rango `0` a `255`), o `-1` cuando termina la lectura.
4. **¿Podría utilizarse este mecanismo para copiar una imagen?**
   Sí. Los flujos de bytes (`FileInputStream` y `FileOutputStream`) copian los datos binarios tal cual sin alterar ni interpretar codificaciones de texto, por lo que son ideales para imágenes, audio, video o ejecutables.

### Parte II — Pregunta de decisión

- **¿Qué utilizaría para procesar un archivo `.txt`?** Flujos de caracteres (`FileReader`/`FileWriter`, idealmente envueltos en `BufferedReader` y `PrintWriter`, o utilidades de `Files`), ya que manejan correctamente la codificación de caracteres (como UTF-8) y permiten leer línea por línea.
- **¿Y para copiar un archivo `.jpg`?** Flujos de bytes (`FileInputStream`/`FileOutputStream` con búfer, o `Files.copy`), porque una imagen es un archivo binario que no debe interpretarse como caracteres.

### Parte VIII — Pregunta sobre archivos temporales

- **¿En qué situaciones podría ser conveniente utilizar un archivo temporal en lugar de un archivo permanente?**
  Cuando se necesitan almacenar datos intermedios durante un proceso (por ejemplo: descargas parciales, procesamiento de archivos grandes antes de reemplazar el original de forma atómica, generación de reportes previos a exportación, caché efímera o pruebas unitarias) que no deben permanecer ocupando espacio ni contaminar los directorios definitivos del usuario.

### Parte IX — Miniactividad de patrones *glob*

1. **Seleccionar todos los archivos Java:** `*.java`
2. **Seleccionar todos los archivos CSV:** `*.csv`
3. **Seleccionar `reporte1.txt` a `reporte9.txt`:** `reporte[1-9].txt` (o `reporte?.txt` si solo hay dígitos del 1 al 9 en esa posición)
4. **Seleccionar archivos que comiencen con `log`:** `log*`

---

## Respuestas a las preguntas de reflexión (Sección 20)

1. **¿Qué es un *stream*?**
   Es una abstracción que representa una secuencia ordenada y continua de datos (bytes o caracteres) que fluyen desde una fuente hacia un programa o desde un programa hacia un destino.
2. **¿Cuál es la diferencia entre un *input stream* y un *output stream*?**
   Un *input stream* (flujo de entrada) se utiliza para leer datos desde una fuente externa (archivo, teclado, red) hacia el programa; un *output stream* (flujo de salida) se utiliza para escribir datos desde el programa hacia un destino externo (archivo, consola, red).
3. **¿Cuál es la diferencia entre flujos de bytes y caracteres?**
   Los flujos de bytes trabajan directamente con unidades binarias de 8 bits sin traducción; los flujos de caracteres trabajan con texto Unicode realizando la conversión automática entre los bytes del archivo y la codificación de caracteres correspondiente (por ejemplo, UTF-8).
4. **¿Cuándo utilizaría `FileInputStream` en lugar de `FileReader`?**
   Cuando el archivo a leer es binario (imágenes, PDFs, audio, archivos comprimidos, clases `.class`) o cuando se requieren los bytes exactos sin conversión de texto.
5. **¿Qué ventaja proporciona `BufferedReader`?**
   Reduce el número de accesos al disco al almacenar datos en un búfer de memoria y ofrece el método `readLine()`, que facilita enormemente la lectura de archivos de texto línea por línea.
6. **¿Qué devuelve `readLine()` cuando termina el archivo?**
   Devuelve `null`.
7. **¿Por qué los flujos con búfer pueden mejorar el desempeño?**
   Porque agrupan múltiples lecturas o escrituras pequeñas en bloques más grandes en memoria, disminuyendo drásticamente la cantidad de llamadas al sistema operativo y accesos físicos al disco.
8. **¿Qué diferencia existe entre una ruta absoluta y una relativa?**
   Una ruta absoluta especifica la ubicación completa desde la raíz del sistema de archivos (por ejemplo, `C:\...\datos\mensaje.txt`); una ruta relativa se interpreta a partir del directorio de trabajo actual del programa (por ejemplo, `datos/mensaje.txt`).
9. **¿Qué representa un objeto `Path`?**
   Representa una ruta jerárquica hacia un archivo o directorio en el sistema de archivos de forma independiente del sistema operativo (sin necesidad de que el archivo exista aún).
10. **¿Cuál es la responsabilidad de la clase `Files`?**
    Proveer métodos estáticos para realizar operaciones sobre archivos y directorios a partir de objetos `Path`: verificar existencia, consultar metadatos, crear, copiar, mover, eliminar, leer y escribir.
11. **¿Qué hace `Files.exists()`?**
    Comprueba si el archivo o directorio representado por un objeto `Path` existe en el sistema de archivos, devolviendo `true` o `false`.
12. **¿Para qué se utiliza `resolve()`?**
    Para combinar o anexar una ruta relativa (como el nombre de un archivo o subdirectorio) a un `Path` base, construyendo una nueva ruta de manera portable.
13. **¿Qué ventaja proporciona `Files.createDirectories()`?**
    Crea el directorio indicado junto con todos los directorios padre inexistentes en la jerarquía y no lanza error si el directorio ya existe.
14. **¿Qué es una expresión *glob*?**
    Es un patrón de coincidencia simplificado (con comodines como `*`, `?` o conjuntos `[abc]`) utilizado para filtrar nombres de archivos o rutas.
15. **¿Qué relación existe entre un `Channel` y un `Buffer` en NIO?**
    Un `Channel` representa la conexión con una fuente o destino de datos (archivo, socket), mientras que un `Buffer` es el contenedor de memoria donde se almacenan los datos transferidos: los datos siempre se leen desde un `Channel` hacia un `Buffer` y se escriben desde un `Buffer` hacia un `Channel`.
16. **¿Qué mecanismo utilizaría para procesar un archivo de texto línea por línea?**
    `BufferedReader` (por ejemplo mediante `Files.newBufferedReader(path, StandardCharsets.UTF_8)`) o `Files.lines(path)`.
17. **¿Qué mecanismo utilizaría para copiar una imagen?**
    Flujos de bytes con búfer (`BufferedInputStream` y `BufferedOutputStream` sobre `FileInputStream`/`FileOutputStream`) o `Files.copy(origen, destino)`.
18. **¿Qué mecanismos de E/S fueron necesarios en el sistema de incidencias?**
    `Path` y `Files` (`exists`, `isRegularFile`, `isDirectory`, `size`, `getLastModifiedTime`, `createDirectories`, `newBufferedReader`, `newBufferedWriter`, `newDirectoryStream` con patrón glob `*.txt`), `BufferedReader` para lectura línea por línea, `PrintWriter` para escritura formateada de los reportes y `Scanner` para la interacción con el usuario.
