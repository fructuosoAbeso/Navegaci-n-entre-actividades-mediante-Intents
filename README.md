# Práctica 1 

## 1. Creación del Proyecto

En esta práctica se creó un proyecto Android utilizando Android Studio,
configurado con compatibilidad para **Jetpack Compose** y soporte
multilenguaje mediante archivos `strings.xml` diferenciados por idioma.
Se reunió la estructura base para trabajar con actividades tradicionales
(`XML`) y Compose en la misma aplicación.

------------------------------------------------------------------------

## 2. Integración de Jetpack Compose

Se añadió Compose al proyecto mediante: - Activación del plugin
*kotlin-compose*. - Uso de `setContent {}` dentro de la actividad. -
Implementación de un `Theme` personalizado utilizando `Material3`. -
Reemplazo progresivo de vistas XML por funciones `@Composable`.

También se migraron los textos visibles en pantalla a recursos
`strings.xml` para asegurar el correcto funcionamiento del sistema de
idiomas.

------------------------------------------------------------------------

## 3. Errores Encontrados y Solución

### **Error 1 -- "Unresolved reference: compose"**

Este error apareció porque el plugin de Compose no estaba habilitado en
el `build.gradle` de nivel superior.\
**Solución:** añadir\
`alias(libs.plugins.kotlin.compose) apply false`

------------------------------------------------------------------------

### **Error 4 -- "Unresolved reference 'FilmotecaTheme'"**

El archivo `theme` no estaba accesible o no se había importado
correctamente.\
**Solución:** reescribir el tema dentro de la actividad y asegurar de
que todas las funciones Compose estaban dentro del mismo archivo o
correctamente importadas.


## 5. Resultado Final

La práctica queda completamente funcional con: - Actividad usando
Jetpack Compose. - Tema dinámico con detección automática de modo
oscuro. - Recursos de texto externalizados para dos idiomas. - Errores
corregidos y proyecto compilable.

------------------------------------------------------------------------

## 6. Conclusión

La práctica permitió comprender cómo integrar Compose en un proyecto
existente, resolver errores típicos de configuración y aplicar buenas
prácticas como el uso de `strings.xml` y la gestión de temas.
