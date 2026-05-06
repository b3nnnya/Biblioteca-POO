# Respuestas Teóricas - Preguntas de Cierre

Este documento contiene las respuestas a las preguntas de cierre propuestas en el apunte complementario del curso.

---

## 15. Preguntas de Cierre

**1. ¿Qué ventaja tiene organizar el proyecto en paquetes?**
Facilita la modularidad y el mantenimiento. Agrupa lógicamente clases con responsabilidades similares y evita colisiones de nombres.

**2. ¿Qué problema podría surgir si toda la lógica estuviera en la clase Main?**
La falta de abstracción y encapsulamiento haría que el código fuera inmanejable, redundante e imposible de someter a pruebas unitarias correctamente (código espagueti).

**3. ¿Qué diferencia existe entre una clase del modelo y una clase controladora?**
La clase del modelo encapsula el estado, los atributos y las reglas estrictas de la entidad (el núcleo del negocio). El controlador no guarda datos del negocio; sólo se encarga de coordinar las peticiones entre la vista y el modelo.

**4. ¿Qué diferencia existe entre asociación y dependencia?**
- **Asociación:** Es una relación estructural a largo plazo. Ejemplo: `Prestamo` tiene un atributo interno de tipo `Libro` y otro de tipo `Usuario`.
- **Dependencia:** Es un uso temporal o de paso. Ejemplo: El controlador recibe u obtiene un objeto pero no lo almacena como atributo permanente de su clase.

**5. ¿Por qué `Prestamo` debe ser una clase independiente?**
Porque actúa como la asociación que conecta dos entidades principales (`Libro` y `Usuario`) y necesita almacenar información propia de esa conexión (las fechas del préstamo, fecha de devolución, y su estado activo o finalizado).

**6. ¿Qué regla impide prestar dos veces el mismo libro?**
La verificación de disponibilidad dentro del método de registro de préstamo en la clase `Biblioteca`, la cual comprueba internamente el estado `!libro.estaDisponible()` y detiene el proceso si es verdadero.

**7. ¿Qué clase debería encargarse de mostrar mensajes al usuario?**
Exclusivamente la clase de la vista, en este caso `BibliotecaVista`.

**8. ¿Qué clase debería encargarse de modificar el estado de un libro?**
La propia clase `Libro` a través del principio de encapsulamiento utilizando sus propios métodos `prestar()` y `devolver()`.

**9. ¿Qué cambios serían necesarios para agregar persistencia en archivos?**
Crear una nueva clase gestora o de servicios responsable de escribir/leer los objetos `ArrayList` de `Biblioteca` usando flujos de datos (ej. serialización con `ObjectOutputStream`) al momento de iniciar y cerrar el programa.

**10. ¿Qué cambios serían necesarios para transformar este sistema en una aplicación con interfaz gráfica?**
Gracias a que se usó el patrón MVC, solo habría que crear una nueva clase vista (ej. hecha con JavaFX o Swing) y conectarla al `BibliotecaController`. Todo el código en el paquete `modelo` quedaría completamente intacto.

**11. ¿Por qué la vista no debería acceder directamente a las listas internas de Biblioteca?**
Para mantener el bajo acoplamiento. La vista no debe conocer ni manipular cómo la biblioteca administra sus datos por dentro, limitándose solo a recibirlos o solicitar su envío a través del intermediario (el controlador).

**12. ¿Qué ventajas tiene que Biblioteca retorne copias de sus listas?**
Asegura que ninguna clase externa (como la vista) pueda modificar accidentalmente los datos originales o alterar la estructura interna de la biblioteca, protegiendo así la integridad de toda la información del sistema.
