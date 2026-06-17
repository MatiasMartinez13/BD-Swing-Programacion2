# BD Swing - Programacion 2

Proyecto con los ejercicios de Java Swing y JDBC de las dos guias practicas.

## Estructura

- `swing/`: ejercicios de interfaces graficas sin base de datos.
- `jdbc/`: ejercicios con MySQL, JDBC, DAO y JTable.
- `sql/`: scripts para crear las bases de datos necesarias.
- `lib/`: librerias externas. Ya esta incluido `mysql-connector-j-9.7.0.jar`.

## Requisitos

- Java JDK 21 o compatible.
- MySQL Server.
- MySQL Workbench o consola `mysql`.
- Visual Studio Code con Extension Pack for Java, o cualquier IDE Java.

## Crear las bases de datos

Abre MySQL Workbench y ejecuta el script que corresponda:

- `sql/ejercicio5_basico_empresa_db.sql`: para `jdbc/ejercicio5_basico`.
- `sql/ejercicio5_mvc_empresa_db.sql`: para `jdbc/ejercicio5_mvc`.
- `sql/ejercicio6_jtable_empresa_db.sql`: para `jdbc/ejercicio6`.
- `sql/ejercicio7_avanzado_empresa_db_avanzado.sql`: para `jdbc/ejercicio7`.

Tambien puedes ejecutar `sql/00_crear_todas_las_bases.sql` para preparar `empresa_db` y `empresa_db_avanzado` de una sola vez:

```powershell
mysql -u root -p < sql/00_crear_todas_las_bases.sql
```

Nota: los ejercicios 5 y 6 usan la misma base `empresa_db`. Si ejecutas varios scripts de esos ejercicios, el ultimo recrea los datos de esa base.

## Configurar la contrasena

Antes de ejecutar JDBC, cambia `tu_contrasena_aqui` por tu clave real de MySQL en:

- `jdbc/ejercicio5_basico/ConexionDB.java`
- `jdbc/ejercicio5_mvc/ConexionDB.java`
- `jdbc/ejercicio6/ConexionDB.java`
- `jdbc/ejercicio7/EmpleadosAvanzadoVista.java`

El usuario configurado es `root`. Si usas otro usuario, cambia tambien `USER`.

## Ejecutar ejercicios Swing

Cada ejercicio tiene su clase con `main`:

- `swing/ejercicio1/FormularioBasico.java`
- `swing/ejercicio2/MiniEditor.java`
- `swing/ejercicio3/PanelPreferencias.java`
- `swing/ejercicio4/PantallaLogin.java`
- `swing/ejercicio6/FormularioNetBeans.java`

En VS Code puedes abrir el archivo y presionar `Run Java`.

## Ejecutar ejercicios JDBC

Primero crea la base de datos con el SQL correspondiente y verifica la contrasena.

Clases principales:

- `jdbc/ejercicio5_basico/OperacionesDB.java`
- `jdbc/ejercicio5_mvc/Main.java`
- `jdbc/ejercicio6/EmpleadosVista.java`
- `jdbc/ejercicio7/EmpleadosAvanzadoVista.java`

Importante: los ejercicios estan en carpetas separadas y varias clases tienen el mismo nombre. Ejecuta o compila un ejercicio por vez.

Ejemplo desde terminal para el ejercicio 6:

```powershell
javac -cp "lib/mysql-connector-j-9.7.0.jar" -d bin/jdbc6 jdbc/ejercicio6/*.java
java -cp "bin/jdbc6;lib/mysql-connector-j-9.7.0.jar" EmpleadosVista
```

Ejemplo para el ejercicio 7:

```powershell
javac -cp "lib/mysql-connector-j-9.7.0.jar" -d bin/jdbc7 jdbc/ejercicio7/*.java
java -cp "bin/jdbc7;lib/mysql-connector-j-9.7.0.jar" EmpleadosAvanzadoVista
```

## Orden recomendado

1. Ejecutar los ejercicios de `swing`.
2. Crear `empresa_db` con `sql/ejercicio5_basico_empresa_db.sql`.
3. Probar `jdbc/ejercicio5_basico`.
4. Ejecutar `sql/ejercicio5_mvc_empresa_db.sql` y probar `jdbc/ejercicio5_mvc`.
5. Ejecutar `sql/ejercicio6_jtable_empresa_db.sql` y probar `jdbc/ejercicio6`.
6. Ejecutar `sql/ejercicio7_avanzado_empresa_db_avanzado.sql` y probar `jdbc/ejercicio7`.
