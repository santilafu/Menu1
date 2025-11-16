# 📝 Menú principal con JMenuBar en Java Swing
## 📌 Descripción de la actividad

La empresa me pidió diseñar el menú principal de una aplicación que todavía es confidencial.
Como no pueden decirme la temática, el menú tenía que ser totalmente genérico, igual al que aparecía como ejemplo en el temario.

Para construirlo he utilizado Java Swing, creando una ventana sencilla que incluye una barra de menú (JMenuBar) con tres menús principales:

- Archivo

- Editar

- Ver

Dentro de cada menú he añadido diferentes opciones para simular un entorno real de trabajo, aunque por ahora no tienen funcionalidad porque en esta actividad solo se evalúa la estructura visual.

## 🧩 Componentes utilizados

Para construir el menú he usado los siguientes componentes de Swing:
```java
Componente	Para qué sirve
JFrame	Ventana principal de la aplicación.
JMenuBar	Barra de menús que aparece en la parte superior.
JMenu	Cada menú principal: Archivo, Editar, Ver.
JMenuItem	Cada opción dentro de un menú (Nuevo, Abrir, Copiar…).
JSeparator	Sirve para añadir líneas divisorias dentro de los menús.
```
No se ha añadido todavía funcionalidad porque esta actividad solo pide representar visualmente el menú.

## 🛠️ Resumen del proceso de desarrollo

1. Creé la ventana (JFrame) con tamaño fijo, centrada en pantalla.

2. Generé la barra de menú (JMenuBar) que servirá de contenedor de todos los menús.

3. Añadí los tres menús principales: Archivo, Editar y Ver.

4. Poblé cada menú con sus JMenuItem correspondientes.

5. Inserté separadores (addSeparator()) para ordenar mejor las opciones.

6. Asigné la barra de menú a la ventana usando setJMenuBar().

7. Finalmente, mostré la ventana con setVisible(true).

## 📷 Resultado visual esperado

La aplicación muestra una ventana con una barra en la parte superior con los menús:
```makefile
Menú: Archivo | Editar | Ver
```

Y dentro del menú Archivo aparecen opciones como:
```markdown
Nuevo
Abrir
Guardar
Guardar Como...
---------
Imprimir
---------
Salir
```

Este diseño coincide con el ejemplo proporcionado en la actividad.

## 🔚 Conclusión

El objetivo de la actividad era crear un menú visual básico siguiendo el ejemplo del módulo.
Se ha construido una estructura limpia, ordenada y totalmente funcional a nivel de interfaz, lista para que en siguientes unidades se puedan añadir acciones reales a cada opción del menú.

## 👨‍🎓 Autor
- Nombre: **Santiago Lafuente Hernandez**
-  Modulo: **Desarrollo de Interfaces**