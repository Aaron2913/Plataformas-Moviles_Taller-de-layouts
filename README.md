# Laboratorio Android | Cinco formas de organizar una interfaz

Proyecto académico desarrollado en **Android Studio con Java y XML** para explorar distintas maneras de distribuir componentes visuales en una aplicación móvil.

En lugar de trabajar con cinco proyectos separados, se construyó una aplicación con un **menú principal** que permite acceder a cada ejercicio. Las pantallas combinan diseño XML con acciones programadas en Java.

## Recorrido por la aplicación

| Pantalla | Layout estudiado | Ejemplo realizado |
|---|---|---|
| Perfil personal | `LinearLayout` | Fotografía, información del estudiante y tres botones de acción |
| Noticia | `RelativeLayout` | Imagen, título, fecha, autor y botón «Leer más» |
| Acceso de usuario | `ConstraintLayout` | Campos de ingreso, casilla «Recordarme» y botones |
| Mensajes y banner | `FrameLayout` | Insignia sobre un icono y texto superpuesto a un fondo |
| Calculadora | `GridLayout` | Teclas numéricas, operaciones y pantalla de resultados |

El archivo `MainActivity.java` administra la botonera inicial y abre cada ejercicio utilizando `Intent`.

## Detalles de implementación

### Perfil: distribución con pesos

La primera pantalla presenta el perfil de **Aaron Robles**, su carrera y una biografía limitada a tres líneas. La información se ordena verticalmente y las acciones **Mensaje**, **Seguir** y **Compartir** se ubican en una fila horizontal.

Se utiliza `layout_width="0dp"` junto con `layout_weight="1"` para repartir el ancho disponible entre los tres botones. La clase `Ejercicio1Activity.java` muestra mensajes breves (`Toast`) al pulsar cada uno.

**Comprobación propuesta:** cambiar temporalmente el peso del botón central a `2` y observar cómo aumenta su proporción de ancho. En el XML entregado, los tres pesos están configurados en `1`.

### Noticia: relaciones entre componentes

La segunda pantalla muestra la noticia **«Nuevos avances en IA y Android»**, fechada el **24 de mayo de 2026**, con autor identificado. El `RelativeLayout` sitúa el texto a continuación de la imagen y organiza fecha y autor debajo del título.

Se emplean `layout_toEndOf`, `layout_below` y `layout_alignBottom`. El botón «Leer más» ejecuta un `Toast` demostrativo desde `Ejercicio2Activity.java`; no abre una página externa.

**Pregunta del ejercicio: ¿qué sucede si se elimina el ID `imgNoticia`?** Las vistas que utilizan `@id/imgNoticia` pierden la referencia que necesitan para establecer su posición. Las reglas relativas dejan de resolverse como estaban previstas, lo que puede alterar la distribución y provocar advertencias o errores de recursos si se mantiene la referencia a un ID inexistente.

### Inicio de sesión: restricciones y guía central

El formulario utiliza `ConstraintLayout` para ordenar el título, los campos de usuario y contraseña, la casilla **Recordarme** y los botones **Ingresar** y **Regresar**.

Una `Guideline` vertical al **50 %** permite dividir el espacio horizontal de los botones. En `Ejercicio3Activity.java`, el botón Ingresar comprueba que los dos campos no estén vacíos y presenta un `Toast` con un mensaje de bienvenida. **Es una validación local de demostración; no existe autenticación contra un servidor**.

**Comprobación propuesta:** probar la orientación horizontal y retirar temporalmente una restricción para observar el comportamiento del elemento afectado.

### Notificaciones: elementos superpuestos

Se crearon dos ejemplos con `FrameLayout`:

- Un icono de campana con un contador rojo **3** ubicado en la esquina inferior derecha mediante `layout_gravity="bottom|end"`.
- Un fondo decorativo con el texto **«¡BIENVENIDO A ANDROID!»** centrado encima.

En `Ejercicio4Activity.java`, tocar el contenedor de la notificación muestra un mensaje indicando que hay tres notificaciones pendientes. El orden de declaración de las vistas influye en cuál se dibuja por encima.

### Calculadora: organización por cuadrícula

La quinta pantalla presenta un teclado construido con `GridLayout`, organizado en cuatro columnas. Incluye números, punto decimal, operaciones básicas, limpiar (`C`) e igual (`=`). El botón de igual ocupa dos columnas mediante `layout_columnSpan="2"`.

La lógica de `Ejercicio5Activity.java` procesa las pulsaciones, almacena los operandos y muestra el resultado. También contempla un mensaje de error al intentar dividir entre cero. **Los paréntesis aparecen en la interfaz, pero el código compartido no implementa operaciones con ellos**.

## Preguntas de reflexión del taller

**1. ¿Qué aporta `ConstraintLayout` frente a varios `LinearLayout` anidados?**  
Permite ubicar componentes mediante restricciones dentro de una jerarquía visual más plana. Esto suele facilitar ajustes de posición y disminuir la necesidad de contenedores intermedios.

**2. ¿Para qué combinar `0dp` y `layout_weight`?**  
En una distribución horizontal con `LinearLayout`, el ancho `0dp` permite que el espacio sobrante se reparta de acuerdo con el peso de cada botón. Con pesos `1–2–1`, el elemento central recibe una proporción doble respecto a cada extremo.

**3. ¿En qué se diferencian `gravity` y `layout_gravity`?**  
`gravity` alinea el contenido dentro de la propia vista. `layout_gravity` especifica cómo se ubica una vista dentro de su contenedor padre, siempre que ese contenedor admita el atributo.

**4. ¿Por qué se usan `dp` para dimensiones y `sp` para textos?**  
Los `dp` ayudan a conservar tamaños visuales coherentes entre pantallas de distinta densidad; los `sp` incorporan además la escala de fuente configurada por el usuario.

**5. ¿Qué inconvenientes tiene anidar demasiados layouts?**  
Produce estructuras más difíciles de entender y modificar, y puede aumentar el trabajo de medición y dibujo. Es preferible eliminar contenedores innecesarios y utilizar restricciones cuando correspondan.

## Organización del código

```text
app/src/main/
├── java/com/example/myapplication3/
│   ├── MainActivity.java
│   ├── Ejercicio1Activity.java
│   ├── Ejercicio2Activity.java
│   ├── Ejercicio3Activity.java
│   ├── Ejercicio4Activity.java
│   └── Ejercicio5Activity.java
└── res/
    ├── layout/
    │   ├── activity_main.xml
    │   ├── activity_ejercicio1_linearlayout.xml
    │   ├── activity_ejercicio2_relativelayout.xml
    │   ├── activity_ejercicio3_constraintlayout.xml
    │   ├── activity_ejercicio4_framelayout.xml
    │   └── activity_ejercicio5_gridlayout.xml
    ├── drawable/
    └── values/
```

El proyecto también contiene una pantalla `HomeActivity.java` adicional.

## Cómo abrirlo

1. Descargar o clonar este repositorio.
2. Abrir en Android Studio la carpeta interna que contiene `settings.gradle.kts`.
3. Permitir la sincronización de Gradle y comprobar que el SDK de Android esté configurado.
4. Seleccionar un emulador o un teléfono Android.
5. Ejecutar `MainActivity` y recorrer los ejercicios desde la botonera principal.

## Evidencias de ejecución

Las capturas deben incorporarse a una carpeta `evidencias/` del repositorio y mostrar: perfil, noticia, formulario, notificaciones y calculadora. **El ZIP analizado no incluye capturas del emulador**, por lo que este apartado queda pendiente de completarse con evidencias reales.

También conviene adjuntar dos pruebas comparativas: pesos de los botones en el perfil y comportamiento del formulario al cambiar la orientación.

## Aprendizajes y recomendaciones

El taller permitió practicar cinco estrategias de distribución: secuencial, relativa, por restricciones, por capas y por cuadrícula. La separación entre los archivos XML y las clases Java hace más fácil identificar qué parte corresponde al diseño y cuál a las interacciones.

Como mejoras futuras se recomienda probar varias resoluciones, extraer textos visibles a `strings.xml`, revisar posibles superposiciones en la tarjeta de noticia y completar la funcionalidad de los paréntesis de la calculadora si se desea utilizarlos.

---

**Evidencias**

Ejercicio 1

<img width="229" height="497" alt="image" src="https://github.com/user-attachments/assets/aefe86ce-0f13-482b-89f8-6a4168cfc8cb" />

Ejercicio 2

<img width="235" height="508" alt="image" src="https://github.com/user-attachments/assets/bdaf7a40-bc54-4424-832a-0c6f9590d99b" />

Ejercicio 3

<img width="237" height="516" alt="image" src="https://github.com/user-attachments/assets/dbf394f3-cef8-4524-9fdf-17f88e5f4937" />

Ejercicio 4

<img width="247" height="521" alt="image" src="https://github.com/user-attachments/assets/b4da0d45-ad82-4a79-abbb-4dd1680564ad" />

Ejercicio 5

<img width="250" height="518" alt="image" src="https://github.com/user-attachments/assets/a94ad97c-9043-4064-9d92-2aed42c0d6ef" />





