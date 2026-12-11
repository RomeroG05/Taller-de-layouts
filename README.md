# Taller práctico: Layouts en Android Studio

Aplicación Android (Kotlin) que practica los cinco layouts principales. Cada ejercicio se abre desde la botonera principal.

| Ejercicio | Layout | Archivo |
|---|---|---|
| 1. Tarjeta de perfil | LinearLayout | `ejercicio1.xml` |
| 2. Tarjeta de noticia | RelativeLayout | `ejercicio2.xml` |
| 3. Pantalla de login | ConstraintLayout | `ejercicio3.xml` |
| 4. Ícono con insignia y banner | FrameLayout | `ejercicio4.xml` |
| 5. Calculadora básica | GridLayout | `ejercicio5.xml` |

## Capturas

### 1. LinearLayout: tarjeta de perfil
Botones repartidos con `layout_weight`, un tercer botón "Compartir" y una biografía limitada con `maxLines`.

![Ejercicio 1](capturas/ej1-resultado.png)

### 2. RelativeLayout: tarjeta de noticia
Autor debajo de la fecha y el botón "Leer más" alineado con `layout_alignBottom`. Si se elimina el `id` de la imagen, las vistas que dependen de ella pierden su referencia y se descolocan.

![Ejercicio 2](capturas/ej2-resultado.png)

### 3. ConstraintLayout: login
CheckBox "Recordarme" y los botones "Ingresar" y "Cancelar" separados por una guideline al 50 %. Una vista sin restricción horizontal queda pegada en x = 0.

![Ejercicio 3](capturas/ej3-resultado.png)

### 4. FrameLayout: insignia y banner
Insignia en la esquina inferior derecha y texto centrado sobre una imagen. La última vista del XML se dibuja encima.

![Ejercicio 4](capturas/ej4-resultado.png)

### 5. GridLayout: calculadora
Teclado de 4 columnas, botón "=" que ocupa dos columnas y pantalla de resultado de 40sp.

![Ejercicio 5](capturas/ej5-resultado.png)

## Preguntas de verificación

- **ConstraintLayout vs. LinearLayout anidados:** jerarquía plana, mejor rendimiento.
- **`0dp` + `layout_weight`:** el espacio se reparte por peso, sin medir el contenido.
- **`gravity` vs. `layout_gravity`:** `gravity` alinea el contenido dentro de la vista; `layout_gravity` alinea la vista dentro de su padre.
- **`dp` y `sp`:** `dp` mantiene el tamaño físico en cualquier pantalla; `sp` además respeta el tamaño de fuente del usuario.
- **Demasiados layouts anidados:** la interfaz se vuelve lenta. Se evita con ConstraintLayout, `<merge>` o `<include>`.

## Ejecutar

```bash
git clone https://github.com/RomeroG05/Taller-de-layouts.git
```

Abre el proyecto en Android Studio y ejecútalo en un emulador.
