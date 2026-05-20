# Sistema de Gestión - Restaurante

Proyecto web Java (NetBeans) con patrón **MVC**: Servlets, JSP, JSTL, EL, DAO y MySQL.

## Estructura del proyecto

```
src/java/
  modelo/     Cliente, Plato, Pedido
  dao/        ClienteDAO, PlatoDAO, PedidoDAO
  controlador/ ClienteServlet, PlatoServlet, PedidoServlet
  util/       Conexion.java
web/
  index.jsp
  jsp/clientes|platos|pedidos/  (listado, registro, edicion)
  WEB-INF/web.xml
  WEB-INF/lib/   (JARs requeridos)
sql/restaurante.sql
```

## Paso 1: Base de datos MySQL

1. Abre **MySQL Workbench** o la consola de MySQL.
2. Ejecuta el archivo `sql/restaurante.sql`.
3. Verifica que exista la base `restaurante` con las tablas y datos de prueba.

## Paso 2: Configurar conexión JDBC

Edita `src/java/util/Conexion.java`:

- `USER`: usuario MySQL (por defecto `root`)
- `PASS`: contraseña de MySQL (por defecto vacía `""`)

## Paso 3: Librerías (WEB-INF/lib)

Copia estos JAR en `web/WEB-INF/lib` (si no están ya):

| Archivo | Descarga Maven |
|---------|----------------|
| mysql-connector-j-8.3.0.jar | com.mysql:mysql-connector-j:8.3.0 |
| jakarta.servlet.jsp.jstl-api-3.0.0.jar | jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api:3.0.0 |
| jakarta.servlet.jsp.jstl-3.0.1.jar | org.glassfish.web:jakarta.servlet.jsp.jstl:3.0.1 |

En NetBeans: clic derecho al proyecto → **Properties** → **Libraries** → **Add JAR/Folder** → selecciona los 3 JAR.

## Paso 4: Ejecutar en NetBeans

1. Inicia **Apache Tomcat** (pestaña Services → Servers → Tomcat → Start).
2. Clic derecho en el proyecto **Restaurante** → **Clean and Build**.
3. Clic derecho → **Run** (F6).
4. Abre en el navegador: `http://localhost:8080/Restaurante/`

## Módulos CRUD

- **Clientes**: `/ClienteServlet?accion=listar`
- **Platos**: `/PlatoServlet?accion=listar`
- **Pedidos**: `/PedidoServlet?accion=listar`

Cada servlet maneja: registrar, listar, editar, eliminar.

## Errores comunes

- **No suitable driver found for jdbc:mysql**:
  1. Verifique que exista `web/WEB-INF/lib/mysql-connector-j-8.3.0.jar`
  2. En NetBeans: **Clean and Build** (Shift+F11)
  3. **Detenga Tomcat**, clic derecho proyecto → **Undeploy**, luego **Run** de nuevo
  4. Si persiste: copie el JAR a `apache-tomcat/lib` y reinicie Tomcat
- **ClassNotFoundException mysql**: falta el JAR del conector en `WEB-INF/lib`.
- **JSP sin datos / ${literal}**: falta JSTL en `WEB-INF/lib`.
- **Error de conexión**: MySQL apagado o credenciales incorrectas en `Conexion.java`.
- **Veo clientes que no agregué (Ana, Luis)**: son datos de prueba del archivo `sql/restaurante.sql`, no de la aplicación.

## Si agregué un cliente y no aparece en MySQL

Significa que la conexión falló (revise la consola de Tomcat). Cuando el driver funciona, insertar y listar usan la misma base `restaurante`.

## Git y GitHub

### 1. Instalar Git (solo una vez)

1. Descarga **Git for Windows**: https://git-scm.com/download/win
2. Instala con las opciones por defecto (incluye **Git Bash**).
3. Cierra y vuelve a abrir **NetBeans** y **Cursor** para que reconozcan `git`.

Configura tu nombre y correo (usa el mismo correo de tu cuenta GitHub):

```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu-correo@ejemplo.com"
```

### 2. Crear el repositorio local (en la carpeta del proyecto)

Abre **Git Bash** o PowerShell en:

`C:\Users\FLOR\Documents\NetBeansProjects\Restaurante`

```bash
cd "C:/Users/FLOR/Documents/NetBeansProjects/Restaurante"
git init
git add .
git status
git commit -m "Proyecto Restaurante MVC: Servlets, DAO, JSP y MySQL"
```

`git status` debe mostrar solo archivos de código y configuración; **no** debe listar `build/` ni `nbproject/private/` (están en `.gitignore`).

### 3. Crear el repositorio en GitHub

1. Entra a https://github.com e inicia sesión.
2. **New repository** → nombre, por ejemplo: `Restaurante`.
3. **No** marques “Add a README” si ya tienes uno local (evita conflictos).
4. Copia la URL del repo, por ejemplo: `https://github.com/TU_USUARIO/Restaurante.git`

### 4. Subir el proyecto (primer push)

```bash
git branch -M main
git remote add origin https://github.com/TU_USUARIO/Restaurante.git
git push -u origin main
```

GitHub pedirá iniciar sesión (navegador o token personal).

### 5. Uso diario (después de cambiar código)

```bash
git add .
git commit -m "Descripción breve del cambio"
git push
```

### 6. Git desde NetBeans (opcional)

Con Git instalado: menú **Team** → **Initialize Repository** (si aún no existe) → **Commit** → **Remote** → **Push**.

### Qué se sube y qué no

| Se sube a GitHub | No se sube (`.gitignore`) |
|------------------|---------------------------|
| `src/`, `web/`, `sql/`, `nbproject/` (excepto private) | `build/`, `dist/` |
| JAR en `web/WEB-INF/lib/` | `nbproject/private/` (rutas de tu Tomcat) |
| `README.md`, `build.xml` | Archivos temporales |

**Nota:** `Conexion.java` tiene usuario y contraseña de MySQL. Para un repo **público** de clase está bien usar una contraseña de prueba; no uses credenciales reales de producción.

### Trabajo en equipo

Cada compañero, después de clonar:

```bash
git clone https://github.com/TU_USUARIO/Restaurante.git
```

Luego en NetBeans: **File → Open Project** y abre la carpeta clonada. Cada uno configura su Tomcat en **Project Properties → Run** y su contraseña MySQL en `Conexion.java`.

---

## Entrega 2 - Checklist

- [x] MVC (modelo, dao, controlador, vistas JSP)
- [x] CRUD Clientes, Platos, Pedidos
- [x] DAO con insertar, listar, buscarPorId, actualizar, eliminar
- [x] JSTL y Expression Language
- [x] Script SQL con relaciones
- [x] Sin Spring Boot
