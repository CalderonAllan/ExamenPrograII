# StockFácil: semana 6 + Reto A + Examen I (Tomcat 9)

Proyecto completo para NetBeans. **Incluye la solución del examen I: no compartir con estudiantes.**

## Qué trae

| Módulo | Dirección | Qué hace |
| --- | --- | --- |
| Categorías (semana 6) | `/stockfacil/categorias` | Listar, crear, editar y desactivar |
| Reto A | `/stockfacil/categorias?buscar=beb` | Cuadro de búsqueda por nombre arriba de la lista |
| Proveedores (examen I) | `/stockfacil/proveedores` | Listar, crear, editar y desactivar, con validaciones |

## Cómo abrirlo

1. En MySQL Workbench ejecutar, en este orden:
   - `sql/stockfacil.sql` (crea la base con categorías y productos; deja todo como nuevo)
   - `sql/proveedor.sql` (crea la tabla de proveedores)
2. En NetBeans: cerrar otros proyectos de StockFácil y usar **File › Open Project** con esta carpeta.
3. Cambiar `USUARIO` y `CLAVE` en `src/main/java/com/stockfacil/config/Conexion.java`.
4. Properties › Run: Server = Apache Tomcat (Tomcat 9), Context Path `/stockfacil`.
5. **Clean and Build** y **Run**.

Este proyecto todavía no tiene login: el login empieza en la semana 10.
