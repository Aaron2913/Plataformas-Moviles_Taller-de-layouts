# Taller Práctico: Layouts en Android Studio

> **Estado de documentación:** en el repositorio remoto disponible no existen actualmente archivos de código Android, XML, Gradle ni recursos. Por tanto, este informe distingue entre los requerimientos del taller y el contenido que puede verificarse. Los fragmentos marcados como referencia conceptual no representan código confirmado del proyecto. Las evidencias permanecen pendientes hasta que se incorporen al repositorio.

## Índice

- [1. Información general](#1-información-general)
- [2. Introducción](#2-introducción)
- [3. Objetivo del taller](#3-objetivo-del-taller)
- [4. Tecnologías utilizadas](#4-tecnologías-utilizadas)
- [5. Comparación de layouts](#5-comparación-de-layouts)
- [6. Pantalla principal](#6-pantalla-principal)
- [7. Desarrollo de los ejercicios](#7-desarrollo-de-los-ejercicios)
  - [Ejercicio 1: LinearLayout — Tarjeta de perfil](#ejercicio-1-linearlayout--tarjeta-de-perfil)
  - [Ejercicio 2: RelativeLayout — Tarjeta de noticia](#ejercicio-2-relativelayout--tarjeta-de-noticia)
  - [Ejercicio 3: ConstraintLayout — Pantalla de login](#ejercicio-3-constraintlayout--pantalla-de-login)
  - [Ejercicio 4: FrameLayout — Ícono con insignia de notificación](#ejercicio-4-framelayout--ícono-con-insignia-de-notificación)
  - [Ejercicio 5: GridLayout — Calculadora básica](#ejercicio-5-gridlayout--calculadora-básica)
- [8. Preguntas de verificación](#8-preguntas-de-verificación)
- [9. Estructura del proyecto](#9-estructura-del-proyecto)
- [10. Instalación y ejecución](#10-instalación-y-ejecución)
- [11. Evidencias](#11-evidencias)
- [12. Conclusiones](#12-conclusiones)
- [13. Recomendaciones](#13-recomendaciones)
- [14. Autor](#14-autor)

## 1. Información general

- **Universidad:** Universidad Técnica Particular de Loja (UTPL).
- **Carrera:** Ingeniería en Computación.
- **Estudiante:** Aaron Robles.
- **Herramienta:** Android Studio.
- **Plantilla:** Empty Views Activity.
- **Lenguaje de programación:** no puede identificarse a partir del repositorio actual, porque no contiene archivos fuente Android (`.kt`, `.java` ni configuración Gradle).

> Esta última información requiere confirmación una vez que se incorporen el código y la configuración del proyecto Android al repositorio.

## 2. Introducción

Los layouts son los contenedores de Android que definen cómo se posicionan y dimensionan las vistas de una interfaz gráfica. Su utilización permite organizar textos, botones, imágenes y controles de manera estable, legible y adaptable a diferentes tamaños y orientaciones de pantalla. Comprender los tipos de contenedores disponibles facilita construir interfaces funcionales sin duplicar estructuras innecesarias y mejora la experiencia de usuario en dispositivos Android.

## 3. Objetivo del taller

El objetivo del taller es investigar y aplicar cinco tipos de layouts de Android para construir interfaces funcionales, ordenadas y adaptables. La práctica permite comparar la organización lineal, basada en relaciones, por restricciones, apilada y tabular, además de relacionar cada diseño con su caso de uso adecuado.

## 4. Tecnologías utilizadas

| Tecnología | Uso en el taller | Estado comprobado |
|---|---|---|
| Android Studio | Entorno de desarrollo y ejecución de la aplicación Android | Indicado en la información del taller |
| XML | Declaración de layouts, vistas, atributos y recursos gráficos | No existen archivos XML en el repositorio actual |
| Kotlin o Java | Lenguaje de la lógica de las actividades | Pendiente de identificación; no hay archivos fuente |
| Gradle | Configuración y compilación del proyecto Android | Pendiente de identificación; no existen archivos Gradle |
| Emulador Android o dispositivo físico | Ejecución y comprobación visual | Herramientas recomendadas por el taller; no puede verificarse su uso |

## 5. Comparación de layouts

| Tipo de layout | Forma de organización | Características | Cuándo utilizarlo | Aplicación dentro del taller |
|---|---|---|---|---|
| `LinearLayout` | Organiza sus hijos en una sola fila o columna según `orientation` | Permite distribución proporcional mediante `layout_weight`; los layouts anidados pueden representar estructuras más complejas | Filas o columnas simples, listas y grupos con distribución uniforme | Tarjeta de perfil con botones distribuidos horizontalmente |
| `RelativeLayout` | Coloca vistas mediante relaciones entre sus identificadores o respecto al contenedor padre | Posicionamiento flexible mediante `layout_below`, `layout_toEndOf`, `layout_alignBottom`, etc. | Interfaces relacionadas o alineadas entre varias vistas | Tarjeta de noticia con autor, fecha, imagen y botón |
| `ConstraintLayout` | Posiciona vistas con restricciones horizontales y verticales respecto a otras vistas, al padre o a líneas guía | Reducir el anidamiento, admite `match_constraint` con `0dp`, márgenes y guideline | Interfaces complejas y adaptables a distintas dimensiones | Pantalla de login y distribución de botones |
| `FrameLayout` | Apila sus vistas sobre el mismo área de ocupación | El último elemento agregado por orden XML suele quedar al frente; `layout_gravity` controla su posición | Insignias, superposición de texto sobre imágenes y banners | Ícono con insignia y banner con texto |
| `GridLayout` | Organiza las vistas en filas y columnas | Permite `columnCount`, pesos de columna y expansión mediante `layout_columnSpan` | Calculadoras, teclados y grupos de datos tabulares | Teclado numérico de una calculadora básica |

## 6. Pantalla principal

No es posible verificar el contenido de `MainActivity` ni el conjunto de XML de navegación porque no existen archivos fuente en el repositorio. De acuerdo con el diseño descrito por el taller, la actividad principal debe mostrar tres iconos horizontales y seis controles de navegación: uno para **HOME** y uno por cada ejercicio. Cada botón debe abrir su respectiva actividad o vista.

**Estado esperado de implementación:**

- `MainActivity` configura el contenido visual y registra la navegación.
- Una fila horizontal contiene los tres iconos solicitados.
- Debajo se presentan seis botones con las rutas HOME y Ejercicios 1–5.
- El botón de inicio permite regresar a la pantalla principal.

**Archivos principales esperados:** no disponibles en el repositorio. La actividad y el layout aún deben incorporar sus rutas reales antes de enlazarlos aquí.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Pantalla principal con navegación](evidencias/main/pantalla-principal.png)
-->

## 7. Desarrollo de los ejercicios

### Ejercicio 1: LinearLayout — Tarjeta de perfil

#### Objetivo

Construir una tarjeta de perfil mediante `LinearLayout`, distribuyendo controles horizontales y verificando el efecto de `layout_weight`.

#### Conceptos aplicados

Se aplica `android:orientation` para definir la dirección de los elementos, `android:gravity` para alinearlos dentro de su contenedor y `android:layout_weight` para repartir el espacio disponible. `android:layout_marginTop` separa visualmente grupos verticales y los `LinearLayout` anidados permiten combinar filas y columnas.

#### Archivos involucrados

No existen archivos XML ni clases Android en el repositorio actual. En consecuencia, no se pueden proporcionar enlaces reales ni confirmar los identificadores utilizados.

#### Explicación de la implementación

La implementación esperada debe utilizar un contenedor vertical para organizar la imagen o avatar, el nombre, la biografía y una fila horizontal de acciones. Dentro de esa fila, los botones **Seguir**, **Compartir** y sus variantes deben utilizar el ancho disponible de forma proporcional. El botón existente de **Seguir** puede tener peso `1`, mientras que un segundo botón con peso `2` ocupa el doble del espacio disponible respecto al primero.

**Referencia conceptual — no extraída de archivos del repositorio:**

```xml
<LinearLayout
    android:orientation="vertical"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_marginTop="16dp">

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:maxLines="3" />

    <LinearLayout
        android:orientation="horizontal"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center">

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Seguir" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Compartir" />
    </LinearLayout>
</LinearLayout>
```

#### Tarea 1. Ejecutar el diseño y comprobar que los dos botones tengan el mismo ancho

Con ambos botones configurados con `layout_width="0dp"` y `layout_weight="1"`, el ancho restante se reparte por igual. El `0dp` indica que el tamaño horizontal no viene dado por un valor fijo y permite que el peso distribuya el espacio. Esta condición no pudo ejecutarse porque el proyecto fuente no está disponible.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Dos botones con ancho equivalente](evidencias/ejercicio1/tarea1-botones-iguales.png)
-->

#### Tarea 2. Cambiar el layout_weight del segundo botón a 2

Si el segundo botón pasa de peso `1` a peso `2`, recibe aproximadamente dos partes del espacio disponible y el primero recibe una parte. Por ejemplo, con dos botones y pesos `1` y `2`, el reparto teórico es aproximadamente `33 %` y `67 %`, respectivamente, antes de considerar márgenes y padding.

**Evidencia antes:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Botones antes del cambio de peso](evidencias/ejercicio1/tarea2-antes.png)
-->

**Evidencia después:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Segundo botón con layout_weight igual a 2](evidencias/ejercicio1/tarea2-despues.png)
-->

#### Tarea 3. Incorporar el botón “Compartir” con el mismo espacio que “Seguir”

Debe agregarse un tercer botón con `layout_width="0dp"` y `layout_weight="1"` dentro del contenedor horizontal. De esta forma, los tres botones reciben una proporción equivalente. No puede confirmarse su existencia ni su distribución con el contenido actual del repositorio.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Botones Seguir y Compartir con distribución equivalente](evidencias/ejercicio1/tarea3-compartir.png)
-->

#### Tarea 4. Incorporar un TextView con una biografía de tres líneas

La biografía debe declararse dentro del contenedor vertical mediante `android:maxLines="3"`. Este atributo limita la visualización a tres líneas como máximo; si el texto es más largo, se puede controlar adicionalmente con `android:ellipsize`. No se verificó el resultado porque no existe el layout real.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![TextView de biografía limitado a tres líneas](evidencias/ejercicio1/tarea4-biografia.png)
-->

### Ejercicio 2: RelativeLayout — Tarjeta de noticia

#### Objetivo

Crear una tarjeta de noticia utilizando relaciones de posición entre una imagen, su texto y un botón.

#### Conceptos aplicados

El ejercicio aplica identificadores únicos y restricciones relativas como `layout_toEndOf`, `layout_below`, `layout_alignParentEnd` y `layout_alignBottom`. Las relaciones permiten que las vistas se adapten a su contenido y se alineen unas con respecto a otras.

#### Archivos involucrados

No existen archivos XML ni clases Android en el repositorio actual. No se pueden confirmar nombres de vistas, imágenes ni actividades.

#### Explicación de la implementación

La tarjeta debería incluir una imagen, un título, una fecha, el nombre del autor y un botón. Las posiciones deben expresarse con relaciones entre IDs. Por ejemplo, el autor se coloca debajo de la fecha y el botón se alinea con el borde inferior de la imagen. Las relaciones deben referir siempre identificadores válidos.

**Referencia conceptual — no extraída de archivos del repositorio:**

```xml
<RelativeLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content">

    <ImageView
        android:id="@+id/noticiaImagen"
        android:layout_width="120dp"
        android:layout_height="120dp" />

    <TextView
        android:id="@+id/noticiaFecha"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_toEndOf="@id/noticiaImagen"
        android:layout_alignParentEnd="true" />

    <TextView
        android:id="@+id/noticiaAutor"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/noticiaFecha"
        android:layout_toEndOf="@id/noticiaImagen" />

    <Button
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_alignBottom="@id/noticiaImagen"
        android:layout_alignParentEnd="true"
        android:text="Leer más" />
</RelativeLayout>
```

#### Tarea 1. Incorporar el nombre del autor debajo de la fecha

El `TextView` del autor debe contener una relación `layout_below` hacia el ID de la fecha y, si corresponde al costado de la imagen, `layout_toEndOf` hacia su ID. El resultado esperado es que el autor aparezca en una línea posterior dentro de la zona de texto.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Nombre del autor debajo de la fecha](evidencias/ejercicio2/tarea1-autor.png)
-->

#### Tarea 2. Alinear el botón “Leer más” con el borde inferior de la imagen

El botón debe referenciar la imagen mediante `android:layout_alignBottom="@id/noticiaImagen"`. Así, la parte inferior del botón se alineará con la parte inferior del ImageView. Al cambiar la posición o altura de la imagen, el botón conservará esa relación.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Botón Leer más alineado con el borde inferior](evidencias/ejercicio2/tarea2-boton.png)
-->

#### Tarea 3. Eliminar el identificador de la imagen y analizar las referencias

Si se elimina `android:id` de la imagen, las vistas que se referencian mediante `@id/noticiaImagen` perderán su objetivo. El XML puede resultar inválido o mostrar errores de referencia, y atributos como `layout_alignBottom` o `layout_toEndOf` dejarán de posicionarlas respecto a la imagen. Como consecuencia, las vistas pueden quedar alineadas según el contenedor padre o en posiciones no previstas. Este comportamiento es esperado, pero no puede comprobarse sin el XML original.

**Evidencia antes:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Tarjeta con identificador de imagen válido](evidencias/ejercicio2/tarea3-antes.png)
-->

**Evidencia después:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Tarjeta después de eliminar el identificador de la imagen](evidencias/ejercicio2/tarea3-despues.png)
-->

### Ejercicio 3: ConstraintLayout — Pantalla de login

#### Objetivo

Diseñar una pantalla de inicio de sesión adaptable mediante restricciones, márgenes y guidelines.

#### Conceptos aplicados

Las restricciones horizontales y verticales fijan cada vista respecto a otra vista, al contenedor padre o a una guideline. `0dp` en combinación con restricciones permite que el componente ocupe el espacio disponible en lugar de un ancho o alto fijo. Los márgenes separan visualmente las vistas sin sustituir las restricciones.

#### Archivos involucrados

No existen archivos XML ni clases Android en el repositorio actual. Por ello, no es posible enlazar ni confirmar el nombre real del layout o actividad.

#### Explicación de la implementación

La pantalla debe contener campos de usuario y contraseña, controles adicionales y botones de acción. En orientación vertical se mantiene una estructura centrada o alineada al padre. En orientación horizontal deben ajustarse márgenes y restricciones para evitar que los componentes se superpongan o queden fuera de pantalla.

**Referencia conceptual — no extraída de archivos del repositorio:**

```xml
<EditText
    android:id="@+id/loginUsuario"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent" />

<EditText
    android:id="@+id/loginPassword"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:layout_marginTop="16dp"
    app:layout_constraintTop_toBottomOf="@id/loginUsuario"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent" />

<CheckBox
    android:id="@+id/loginRecordarme"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="Recordarme"
    app:layout_constraintTop_toBottomOf="@id/loginPassword" />
```

#### Tarea 1. Girar el emulador y analizar la orientación horizontal

La interfaz debe seguir siendo usable en horizontal. Si los márgenes son excesivos, los elementos pueden concentrarse en una columna demasiado estrecha o requerir desplazamiento. En una implementación adaptable podrían reducirse márgenes, aumentar el ancho disponible o reorganizar acciones mediante guidelines. El resultado no puede verificarse sin un APK o un layout real.

**Evidencia vertical:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Login en orientación vertical](evidencias/ejercicio3/tarea1-vertical.png)
-->

**Evidencia horizontal:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Login en orientación horizontal](evidencias/ejercicio3/tarea1-horizontal.png)
-->

#### Tarea 2. Incorporar el CheckBox “Recordarme”

El CheckBox debe colocarse entre la contraseña y el botón de ingreso. Para ello, su borde superior se restringe debajo del campo de contraseña y el botón de ingreso se restringe debajo del CheckBox. De este modo, si cambia la altura del campo anterior, el CheckBox y el botón conservan su relación.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![CheckBox Recordarme ubicado debajo de la contraseña](evidencias/ejercicio3/tarea2-recordarme.png)
-->

#### Tarea 3. Usar una guideline vertical al 50 %

Una guideline vertical con porcentaje `50%` divide el área disponible en dos regiones iguales. El botón **Ingresar** puede restringirse a la mitad izquierda y el botón **Cancelar** a la mitad derecha mediante las restricciones inicial y final. En una guideline vertical, por ejemplo:

```xml
<androidx.constraintlayout.widget.Guideline
    android:id="@+id/guideline50"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    app:layout_constraintGuide_percent="0.5" />
```

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Botones Ingresar y Cancelar distribuidos con guideline al 50 %](evidencias/ejercicio3/tarea3-guideline.png)
-->

#### Tarea 4. Eliminar una restricción horizontal

Si se elimina una restricción horizontal, por ejemplo `Start_toStartOf`, el componente puede quedar sin posición horizontal definida respecto al eje X o conservar solamente su restricción opuesta. El desplazamiento final depende de las restricciones restantes y de la propiedad de posicionamiento; puede verse desplazado, centrado de manera implícita o superpuesto en el diseñador. Debe retirarse una restricción real desde el XML o el inspector para comprobarlo.

**Evidencia antes:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Vista con restricción horizontal completa](evidencias/ejercicio3/tarea4-antes.png)
-->

**Evidencia después:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Vista después de eliminar una restricción horizontal](evidencias/ejercicio3/tarea4-despues.png)
-->

### Ejercicio 4: FrameLayout — Ícono con insignia de notificación

#### Objetivo

Representar capas visuales mediante `FrameLayout`, colocando una insignia sobre un ícono y un texto sobre una imagen de fondo.

#### Conceptos aplicados

`FrameLayout` apila vistas ocupando el área disponible. La primera vista declarada queda debajo y las posteriores aparecen encima. `layout_gravity` controla la posición de una vista dentro del contenedor.

#### Archivos involucrados

No existen archivos XML ni recursos gráficos en el repositorio actual. Por tanto, no pueden enlazarse ni confirmar nombres de archivos e imágenes.

#### Explicación de la implementación

Se espera utilizar un ícono como vista base y una insignia de forma circular como vista superior. Su ubicación puede hacerse con `layout_gravity="bottom|end"` o su combinación equivalente. Para el banner, una imagen ocupa el contenedor y un `TextView` aparece encima y se centra.

**Referencia conceptual — no extraída de archivos del repositorio:**

```xml
<FrameLayout
    android:layout_width="120dp"
    android:layout_height="120dp">

    <ImageView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:src="@drawable/icono" />

    <TextView
        android:layout_width="24dp"
        android:layout_height="24dp"
        android:layout_gravity="bottom|end"
        android:gravity="center"
        android:text="3" />
</FrameLayout>
```

#### Tarea 1. Trasladar la insignia a la esquina inferior derecha

La insignia debe usar `android:layout_gravity="bottom|end"`. Esto combina alineación inferior y final; en diseño LTR equivale a la esquina inferior derecha. El resultado no pudo verificarse porque no existe el layout.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Insignia de notificación en la esquina inferior derecha](evidencias/ejercicio4/tarea1-insignia.png)
-->

#### Tarea 2. Cambiar el orden de las vistas en XML

En `FrameLayout`, los elementos posteriores en el XML se dibujan sobre los anteriores si ocupan el mismo espacio. Por ello, si se declara la insignia antes del ícono, el ícono puede quedar al frente y ocultar parte de la insignia. La última vista declarada es la que normalmente queda encima.

**Evidencia antes:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Orden original de las vistas en FrameLayout](evidencias/ejercicio4/tarea2-antes.png)
-->

**Evidencia después:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Resultado después de cambiar el orden XML](evidencias/ejercicio4/tarea2-despues.png)
-->

#### Tarea 3. Crear un segundo ejemplo con imagen de fondo y texto centrado

Debe usarse una imagen como primera vista del contenedor y un `TextView` como segunda vista. El texto debe tener `layout_gravity="center"` y, preferiblemente, `gravity="center"` para centrar tanto su posición como su contenido. La existencia de la imagen y el banner no puede comprobarse con los archivos actuales.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Banner con imagen de fondo y texto centrado](evidencias/ejercicio4/tarea3-banner.png)
-->

### Ejercicio 5: GridLayout — Calculadora básica

#### Objetivo

Crear la distribución visual de una calculadora con filas y columnas, separando el diseño gráfico de la lógica de operaciones.

#### Conceptos aplicados

`columnCount` fija la cantidad de columnas. `layout_columnWeight` permite repartir el ancho proporcionalmente y `layout_columnSpan` hace que una vista ocupe varias columnas.

#### Archivos involucrados

No existen archivos XML ni clases Android en el repositorio actual. No puede comprobarse qué botones, identificadores o cálculo están implementados.

#### Explicación de la implementación

El diseño esperado utiliza `GridLayout` con cuatro columnas y una pantalla superior alineada a la derecha. Los botones ocupan filas y columnas según su posición. `GridLayout` organiza la interfaz, pero no calcula operaciones por sí mismo: la lógica requiere un manejador de eventos y variables o expresiones en el código de la actividad.

**Referencia conceptual — no extraída de archivos del repositorio:**

```xml
<GridLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:columnCount="4">

    <Button
        android:layout_width="0dp"
        android:layout_columnWeight="1"
        android:text="C" />

    <Button
        android:layout_width="0dp"
        android:layout_columnWeight="1"
        android:text="+" />

    <Button
        android:layout_width="0dp"
        android:layout_columnWeight="1"
        android:text="-" />

    <Button
        android:layout_width="0dp"
        android:layout_columnWeight="1"
        android:text="=" />
</GridLayout>
```

#### Tarea 1. Completar el teclado con los números y las teclas

El teclado debe incluir los números `7–9` según una distribución de cuatro columnas, además de los rangos `4–6`, `1–3` y las teclas `C`, `=`, `+`, `-` y `×`. El arreglo debe probarse visualmente para asegurar que no queden columnas vacías ni botones fuera de posición.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Teclado completo de la calculadora](evidencias/ejercicio5/tarea1-teclado.png)
-->

#### Tarea 2. Configurar el botón “=” para ocupar dos columnas

El botón debe configurar `android:layout_columnSpan="2"` y ocupar el ancho correspondiente mediante `layout_width="0dp"` con `layout_columnWeight="1"` o su distribución equivalente. Esto hace que se extienda sobre dos columnas del grid. El atributo no convierte al botón en una operación automática.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Botón igual ocupando dos columnas](evidencias/ejercicio5/tarea2-dos-columnas.png)
-->

#### Tarea 3. Incorporar un TextView encima del teclado

Se debe incorporar un `TextView` sobre el teclado, alineado a la derecha y con `android:textSize="40sp"`. Puede mostrar inicialmente `0` y actualizarse desde la actividad al presionar teclas o calcular el resultado.

**Evidencia de ejecución:**

> Pendiente de incorporar captura de pantalla.

<!-- Descomentar cuando se agregue la imagen:
![Resultado alineado a la derecha con tamaño 40 sp](evidencias/ejercicio5/tarea3-resultado.png)
-->

**Diferencia entre interfaz y lógica:** `GridLayout` organiza los elementos visuales, mientras que la lógica de operaciones depende de clases Java o Kotlin, listeners de clic y variables de estado. Con el repositorio actual no es posible afirmar que exista una implementación funcional de suma, resta, multiplicación, limpieza o cálculo. La interfaz puede estar construida sin que las operaciones estén implementadas, o viceversa.

## 8. Preguntas de verificación

### Pregunta 1

**¿Qué ventajas tiene ConstraintLayout en comparación con varios LinearLayout anidados?**

`ConstraintLayout` permite describir una interfaz mediante relaciones directas y puede reducir la cantidad de contenedores anidados. Esto disminuye la complejidad del árbol de vistas, puede mejorar el tiempo de medición y facilita mantener alineaciones y adaptaciones con una jerarquía más plana.

### Pregunta 2

**¿Cuál es la finalidad de combinar 0dp con layout_weight?**

En un `LinearLayout`, `0dp` indica que Android no asignará un ancho fijo y `layout_weight` determinará cómo se reparte el espacio restante. Así, pesos iguales producen partes iguales y pesos distintos producen partes proporcionales.

### Pregunta 3

**¿En qué se diferencian gravity y layout_gravity?**

`gravity` modifica la posición del contenido dentro de una vista, por ejemplo el texto dentro de un botón. `layout_gravity` modifica la posición de la vista dentro de su contenedor padre.

### Pregunta 4

**¿Por qué se utilizan dp para las dimensiones y sp para el tamaño del texto?**

`dp` representa una unidad independiente de la densidad y mantiene proporciones físicas similares en pantallas con distintas densidades. `sp` también se escala por densidad y además puede respetar la configuración de tamaño de fuente del usuario, por lo que es apropiado para texto.

### Pregunta 5

**¿Qué inconvenientes produce anidar demasiados layouts y cómo se pueden evitar?**

El anidamiento excesivo aumenta la cantidad de mediciones y diseños necesarios, dificulta el mantenimiento y puede afectar el rendimiento. Puede evitarse usando layouts planos como `ConstraintLayout`, eliminando contenedores innecesarios, reutilizando componentes y aplicando relaciones claras.

## 9. Estructura del proyecto

```text
Plataformas-Moviles_Taller-de-layouts/
├── .git/
├── README.md
└── evidencias/
    ├── main/
    │   └── .gitkeep
    ├── ejercicio1/
    │   └── .gitkeep
    ├── ejercicio2/
    │   └── .gitkeep
    ├── ejercicio3/
    │   └── .gitkeep
    ├── ejercicio4/
    │   └── .gitkeep
    └── ejercicio5/
        └── .gitkeep
```

- **`README.md`:** contiene la documentación académica y los espacios reservados para evidencias.
- **`evidencias/`:** almacena las capturas organizadas por ejercicio y sin archivos ficticios.
- **`evidencias/main/`:** contendrá la captura de la pantalla principal.
- **`evidencias/ejercicio1/` a `ejercicio5/`:** contendrán las imágenes de comprobación de sus tareas.
- **`.gitkeep`:** mantiene visibles en Git las carpetas de evidencias que todavía no contienen capturas.

No existen otros directorios o archivos Android visibles en `main`. Por lo tanto, no se pueden mostrar ni explicar `app/src/main/java`, `app/src/main/res/layout`, `AndroidManifest.xml`, módulos Gradle o actividades reales.

## 10. Instalación y ejecución

1. **Clonar el repositorio**

   ```bash
   git clone https://github.com/Aaron2913/Plataformas-Moviles_Taller-de-layouts.git
   cd Plataformas-Moviles_Taller-de-layouts
   ```

2. **Abrir el proyecto en Android Studio**

   Utilice **File > Open** y seleccione la carpeta raíz que contiene `settings.gradle` o `settings.gradle.kts`. Actualmente, el repositorio no contiene esos archivos ni un módulo `app`, por lo que Android Studio no puede abrirlo como proyecto Android hasta incorporar el código fuente.

3. **Sincronizar Gradle**

   Cuando el proyecto Android esté presente, abra **Sync Project with Gradle Files**. Android Studio descargará las dependencias declaradas y generará la estructura necesaria.

4. **Configurar un emulador o conectar un dispositivo físico**

   Cree un Android Virtual Device desde el Device Manager o habilite la depuración USB en un dispositivo físico. Seleccione una versión de Android compatible con el `minSdk` del proyecto.

5. **Ejecutar la aplicación**

   Seleccione el módulo `app` y pulse **Run** o use `Shift + F10`. Corrija primero cualquier error de compilación o configuración indicado por Android Studio.

6. **Acceder a cada ejercicio desde la pantalla principal**

   Una vez verificable el proyecto Android, abra la aplicación y use el botón **HOME** para volver a la navegación principal. Los seis accesos deberán dirigir a la pantalla principal y a los cinco ejercicios.

## 11. Evidencias

Las imágenes de ejecución no se han generado ni incluido porque no existe una aplicación Android ejecutable ni capturas disponibles en el repositorio. Después de ejecutar el proyecto, cada archivo puede añadirse dentro de la carpeta correspondiente usando el formato que se reserva debajo de las tareas.

Convención sugerida:

```text
evidencias/
├── main/
├── ejercicio1/
├── ejercicio2/
├── ejercicio3/
├── ejercicio4/
└── ejercicio5/
```

Las carpetas están listas y contienen `.gitkeep`. Al reemplazar una evidencia, descomente el comentario `![Descripción](ruta)` correspondiente en esta sección.

## 12. Conclusiones

1. El taller permite aprender las características y diferencias de los cinco layouts principales de Android, cada uno adecuado para una forma distinta de organizar componentes.
2. Una interfaz ordenada depende de IDs claros, relaciones precisas y una jerarquía visual que facilite la ubicación y alineación de cada vista.
3. Las interfaces adaptables requieren restricciones, unidades proporcionales y pruebas en distintas orientaciones y tamaños de pantalla.
4. Seleccionar el layout adecuado reduce el anidamiento innecesario, mejora la legibilidad del XML y produce diseños más mantenibles.

## 13. Recomendaciones

1. Utilizar identificadores descriptivos y consistentes para actividades, vistas y recursos.
2. Evitar layouts profundamente anidados y preferir estructuras planas o relaciones claras cuando existan muchas vistas.
3. Ejecutar y revisar el diseño en varias dimensiones, densidades y orientaciones antes de entregarlo.
4. Mantener separada la interfaz de la lógica y documentar los cambios visuales junto con sus capturas correspondientes.

## 14. Autor

- Aaron Robles.
- Ingeniería en Computación.
- Universidad Técnica Particular de Loja.