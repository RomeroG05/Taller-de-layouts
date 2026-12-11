# Taller práctico: Layouts en Android Studio

**Entorno:** Android Studio (plantilla *Empty Views Activity*) · Kotlin

## Objetivo

Investigar y aplicar los principales tipos de layouts de Android Studio (LinearLayout, RelativeLayout, ConstraintLayout, FrameLayout y GridLayout) para construir interfaces funcionales, ordenadas y adaptables a distintos tamaños de pantalla.

Sobre el proyecto desarrollado en clases, cada ejercicio tiene su propia ventana, que se abre desde la botonera principal (`MainActivity`).

## Estructura del proyecto

| Ejercicio | Layout | Activity | XML |
|---|---|---|---|
| 1. Tarjeta de perfil | LinearLayout | `Ejercicio1.kt` | `ejercicio1.xml` |
| 2. Tarjeta de noticia | RelativeLayout | `Ejercicio2.kt` | `ejercicio2.xml` |
| 3. Pantalla de login | ConstraintLayout | `Ejercicio3.kt` | `ejercicio3.xml` |
| 4. Ícono con insignia | FrameLayout | `Ejercicio4.kt` | `ejercicio4.xml` |
| 5. Calculadora básica | GridLayout | `Ejercicio5.kt` | `ejercicio5.xml` |

Los XML están en `app/src/main/res/layout/` y las Activities en `app/src/main/java/com/example/myapplication/`.

## Repaso rápido

| Layout | Cómo organiza las vistas | Úsalo cuando... |
|---|---|---|
| LinearLayout | En una fila o columna (`orientation`) | Necesitas apilar elementos o repartir espacio con `layout_weight` |
| RelativeLayout | Por posición respecto a otras vistas o al padre | Interfaces simples con relaciones del tipo "debajo de" o "a la derecha de" |
| ConstraintLayout | Mediante restricciones entre vistas | Pantallas complejas con jerarquía plana (recomendado por Google) |
| FrameLayout | Apila vistas una sobre otra | Superponer elementos, como una insignia sobre una imagen |
| GridLayout | En filas y columnas | Cuadrículas como calculadoras o galerías |

---

## Ejercicio 1: LinearLayout · Tarjeta de perfil

**Meta:** tarjeta de perfil con foto, nombre, carrera y dos botones del mismo ancho.
**Conceptos:** `orientation`, `gravity`, `layout_weight`, `layout_marginTop`, layouts anidados.

**Tareas**

1. Verificar que ambos botones ocupan el mismo ancho.
2. Cambiar el `layout_weight` del segundo botón a 2.
   > El botón aumenta su tamaño en horizontal: recibe el doble del espacio sobrante que el primero.

   ![layout_weight = 2](capturas/ej1-weight-2.png)

3. Agregar un tercer botón "Compartir" que ocupe el mismo espacio que "Seguir".
4. Agregar debajo un TextView con una biografía de tres líneas, limitada con `android:maxLines`.

   ![Botón Compartir y biografía](capturas/ej1-boton-compartir-bio.png)

**Resultado final**

![Resultado ejercicio 1](capturas/ej1-resultado.png)

---

## Ejercicio 2: RelativeLayout · Tarjeta de noticia

**Meta:** tarjeta con imagen a la izquierda, título y fecha a su derecha y un botón "Leer más" alineado al final.
**Conceptos:** `layout_toEndOf`, `layout_below`, `layout_alignParentEnd`, `id`.

**Tareas**

1. Agregar un TextView con el nombre del autor, debajo de la fecha.
2. Mover el botón "Leer más" para alinearlo al borde inferior de la imagen con `layout_alignBottom`.
3. ¿Qué pasaría si se elimina el `id` de la imagen?
   > Las vistas ancladas a ella pierden su referencia y no tienen punto de anclaje. Las relaciones se rompen y esas vistas se van a la esquina superior izquierda (0,0) o se amontonan; puede que el proyecto ni siquiera compile. Cada vista se posiciona en relación con otra y la identifica por su `id`.

   ![Sin id en la imagen](capturas/ej2-sin-id.png)

**Resultado final**

![Resultado ejercicio 2](capturas/ej2-resultado.png)

---

## Ejercicio 3: ConstraintLayout · Pantalla de login

**Meta:** pantalla de inicio de sesión con título, dos campos de texto, un botón y un enlace de registro, centrados y adaptables.
**Conceptos:** restricciones horizontales y verticales, `0dp` (match constraint), márgenes entre vistas.

**Tareas**

1. Rotar el emulador a horizontal. ¿La pantalla sigue siendo usable?
   > No del todo: los campos se estiran demasiado y el teclado tapa los botones.
   > **Ajuste:** menos `marginTop` (8dp), más `marginStart`/`marginEnd` (64dp) y todo dentro de un `ScrollView`.

   ![Login en horizontal](capturas/ej3-horizontal.png)

2. Agregar un CheckBox "Recordarme" entre la contraseña y el botón, actualizando las restricciones.
3. Usar una guideline vertical al 50 % para colocar "Ingresar" y "Cancelar" lado a lado.
4. Eliminar una restricción horizontal y explicar el resultado.
   > La vista queda pegada al borde izquierdo (x = 0) en el emulador. Sin restricción horizontal, ConstraintLayout no tiene referencia en el eje X. En el editor puede verse bien porque usa `tools:layout_editor_absoluteX`, que no se aplica en ejecución. Por eso Android Studio avisa: *"This view is not constrained horizontally"*.

   ![Vista sin restricción horizontal](capturas/ej3-sin-restriccion.png)

**Resultado final**

![Resultado ejercicio 3](capturas/ej3-resultado.png)

---

## Ejercicio 4: FrameLayout · Ícono con insignia de notificación

**Meta:** superponer un contador de notificaciones sobre un ícono.
**Conceptos:** apilamiento de vistas y `layout_gravity`.

**Tareas**

1. Mover la insignia a la esquina inferior derecha (`layout_gravity="bottom|end"`).

   ![Insignia abajo a la derecha](capturas/ej4-insignia-inferior.png)

2. Cambiar el orden de las vistas en el XML. ¿Qué vista queda al frente y por qué?
   > Al frente queda el TextView. En un FrameLayout las vistas se dibujan en el orden del XML, así que la última se pinta encima de las anteriores.

   ![Orden de las vistas](capturas/ej4-orden-vistas.png)

3. Segundo ejemplo: imagen de fondo con un texto centrado encima (banner).

   ![Banner](capturas/ej4-banner.png)

**Resultado final**

![Resultado ejercicio 4](capturas/ej4-resultado.png)

---

## Ejercicio 5: GridLayout · Calculadora básica

**Meta:** teclado de una calculadora de 4 columnas.
**Conceptos:** `columnCount`, `layout_columnWeight`, `layout_columnSpan`.

**Tareas**

1. Completar el teclado con las filas 4–6 y 1–3 y las teclas C, =, +, -, ×.
2. Hacer que el botón "=" ocupe dos columnas.
3. Agregar encima del teclado un TextView de pantalla (alineado a la derecha, `textSize` 40sp).

   ![Teclado de la calculadora](capturas/ej5-teclado.png)

**Resultado final**

![Resultado ejercicio 5](capturas/ej5-resultado.png)

---

## Preguntas de verificación

**¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**
Permite armar diseños complejos con una jerarquía plana, sin anidar. Eso mejora el rendimiento y facilita posicionar unas vistas respecto a otras.

**¿Para qué sirve usar `0dp` junto con `layout_weight`?**
Con `0dp` el tamaño no se mide por el contenido: el espacio disponible se reparte según el peso de cada vista, y se ahorra una medición extra.

**¿Cuál es la diferencia entre `gravity` y `layout_gravity`?**
`gravity` alinea el contenido dentro de la vista; `layout_gravity` alinea la vista dentro de su contenedor padre.

**¿Por qué se recomienda usar `dp` para medidas y `sp` para texto?**
`dp` mantiene el mismo tamaño físico en cualquier densidad de pantalla. `sp` hace lo mismo y además respeta el tamaño de fuente que el usuario configura en el sistema.

**¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
Cada nivel de anidación agrega pasadas de medición y dibujo, y la interfaz se vuelve lenta. Se evita con ConstraintLayout para aplanar la jerarquía, o con `<merge>` e `<include>`.

## Cómo ejecutar

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/RomeroG05/Taller-de-layouts.git
   ```
2. Abrir la carpeta en Android Studio y esperar la sincronización de Gradle.
3. Ejecutar la app en un emulador o dispositivo y elegir el ejercicio en la botonera principal.
