## Instrucciones de Ejecución

1. Clona el repositorio o descomprime el proyecto.
2. Asegúrate de tener Java y Maven instalados.
3. Ejecuta los tests con:

```bash
mvn clean test
```

4. Revisa:
   - Capturas en `screenshots/`
   - Reporte HTML en `target/surefire-reports/emailable-report.html`

---

## Evidencias

- Capturas automáticas al detectar errores (guardadas en `screenshots/`)
- Logs por consola
- Reporte consolidado en HTML con resumen de pruebas

---

## Datos de prueba

Archivo CSV en `testdata/usuarios.csv` con múltiples combinaciones:

```csv
usuario,contrasena
admin,admin123
user1,password1
invalido,password
user2,12345678
demo,test123
lockeduser,wrongpass
```

---

## Estructura Técnica

- **POM** (Page Object Model) aplicado con 2 páginas:
  - `PaginaLogin.java`
  - `PaginaRegistro.java`
- 4 escenarios con `asserts`, esperas explícitas y validaciones dinámicas.
- 2 navegadores soportados: **Chrome** y **Firefox**

---

## Presentación (opcional)

Se recomienda grabar un video corto mostrando:
- La estructura del código
- La ejecución de los tests
- Las capturas y el reporte final

---

## Conclusión

Este proyecto sirve como base para pruebas de regresión en sprints futuros, garantizando calidad, trazabilidad y rapidez en la validación de cambios.
