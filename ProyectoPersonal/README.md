# Gastos – gestor de gastos personales (Java Swing)

Aplicación de escritorio con interfaz gráfica Swing y almacenamiento local H2.

## Funciones
- Añadir gastos con fecha, descripción, categoría e importe (validados).
- Tabla ordenable (clic en la cabecera de cada columna).
- Gráfico de barras con el total por categoría.
- Total general y eliminación de uno o varios gastos (selección + botón o tecla Supr).
- Calendario mensual con notas guardadas por fecha; la última nota también se muestra en la ventana principal.
- Orden de gastos por fecha más reciente, fecha más antigua o descripción alfabética.
- Se guardan solos en una base H2 local en `~/.gastos-swing/gastos.mv.db` y se cargan al abrir.
- Al usar H2 por primera vez, migra automáticamente los datos del antiguo `gastos.csv`.

## Requisitos
Java 11 o superior (JRE para ejecutar, JDK para compilar) y el controlador H2 incluido en `lib/h2-2.4.240.jar`.

## Ejecutar
- Windows: doble clic en `ejecutar.bat` (o `java -jar gastos.jar`)
- Linux/macOS: `./ejecutar.sh`

## Abrir en un IDE
IntelliJ IDEA / Eclipse / NetBeans / VS Code: abre la carpeta como proyecto Java existente,
marca `src` como carpeta de código fuente y ejecuta la clase `gastos.Main`.
Ver `compilar.txt` para compilar desde la terminal.

## Estructura
```
src/gastos/Main.java            punto de entrada
src/gastos/MainFrame.java       ventana, formulario, validación y ordenación
src/gastos/CalendarioNotasDialog.java calendario mensual y notas
src/gastos/GastoTableModel.java modelo de la tabla
src/gastos/ChartPanel.java      gráfico dibujado con Graphics2D
src/gastos/GastoStore.java    persistencia en H2
src/gastos/Gasto.java           modelo de datos
```
