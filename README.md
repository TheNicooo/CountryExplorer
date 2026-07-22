# Desafío Técnico Android - Explorador de Países (Live Coding)

## Objetivo

Implementar la pantalla de **detalle de un país** y conectar la navegación desde el listado existente. La aplicación utiliza la API pública [APICountries](https://www.apicountries.com/) para obtener información de países del mundo.

**API Documentation:** https://www.apicountries.com/docs

**Duración:** 1 hora

---

## Estado Actual del Proyecto

El proyecto base incluye:

- ✅ Pantalla de bienvenida funcional
- ✅ Pantalla de listado de países con búsqueda y filtro por región
- ✅ Retrofit configurado con el servicio de API
- ✅ Navegación básica (Welcome → List)
- ✅ Modelos de datos (DTO)
- ✅ Theme configurado

---

## API Reference

Base URL: `https://www.apicountries.com/`

| Endpoint | Descripción |
|----------|-------------|
| `GET /countries` | Todos los países |
| `GET /alpha/{code}` | País por código alpha2 o alpha3 |
| `GET /name/{name}` | Buscar por nombre |
| `GET /region/{region}` | Filtrar por región |
| `GET /capital/{capital}` | Buscar por capital |
| `GET /borders/{name}` | Países fronterizos |

La API es **pública y gratuita**, no requiere autenticación ni API key.

---

## Qué debe implementar el candidato

### 1. Pantalla de Detalle del País

Al seleccionar un país desde el listado, se debe navegar a una pantalla de detalle que muestre:

- Mapa con un marcador en las coordenadas del país.
- Bandera del país.
- Nombre y nombre nativo.
- Capital.
- Región y subregión.
- Población (formateada).
- Área (km²).
- Idiomas.
- Monedas.
- Zonas horarias.
- Países fronterizos.
- Botón o acción para volver al listado.

### 2. Navegación

- Conectar la navegación desde el listado hacia el detalle.
- Pasar la información necesaria entre pantallas.
- Mantener el estado de filtros/búsqueda al volver.

### 3. Manejo de Estados

- Loading mientras se cargan datos adicionales (si aplica).
- Error con opción de reintentar.
- Visualización correcta de datos vacíos o nulos.

---

## Requerimientos Técnicos

### Patrón de Arquitectura

La pantalla de detalle **debe** implementarse siguiendo el patrón **MVI (Model-View-Intent)**:

- **State**: Un único data class inmutable que represente todo el estado de la pantalla.
- **Intent**: Sealed class con todas las acciones posibles del usuario.
- **ViewModel**: Procesa los intents y emite un único flujo de estado.

Se provee el archivo `CountryDetailContract.kt` como guía de la estructura esperada.

> Nota: El listado existente no sigue este patrón. El candidato puede refactorizarlo si lo desea (bonus), pero no es obligatorio.

### Otros requerimientos

- Utilizar **Jetpack Compose** para la UI.
- Utilizar **Kotlin Coroutines y Flow** para operaciones asíncronas.
- Construir la navegación utilizando **Navigation Compose**.
- El código debe compilar y ejecutarse sin errores.
- Separar correctamente las responsabilidades.

---

## Consideraciones

- El proyecto base contiene código existente que **puede ser modificado** si el candidato lo considera necesario.
- La API es pública y no requiere autenticación.
- Para el mapa se incluye la dependencia de Maps Compose. Se requiere configurar una API Key válida de Google Maps.
- El candidato puede agregar dependencias adicionales si lo justifica.

---

## Criterios de Evaluación

| Criterio | Peso |
|----------|------|
| Implementación correcta de MVI | Alto |
| Calidad y legibilidad del código | Alto |
| Uso correcto de Jetpack Compose | Alto |
| Manejo de estados (loading/error/success) | Alto |
| Separación de responsabilidades | Medio |
| Navegación y paso de datos entre pantallas | Medio |
| Manejo de edge cases y nullability | Medio |
| Decisiones técnicas fundamentadas | Medio |

---

## Extras (Opcional - valor agregado)

- [ ] Detectar y corregir bugs existentes en el código base.
- [ ] Implementar inyección de dependencias (Hilt/Koin).
- [ ] Separar modelo de dominio del DTO.
- [ ] Refactorizar el listado existente a MVI.
- [ ] Animaciones o transiciones.
- [ ] Tests unitarios.
- [ ] Manejo de conectividad (offline state).

---

## Tecnologías Disponibles

- Kotlin
- Jetpack Compose
- Material Design 3
- Kotlin Coroutines / Flow
- Retrofit / OkHttp
- Navigation Compose
- Google Maps Compose
- Coil (carga de imágenes)

---

## Entrega

Al finalizar la sesión de live coding:

1. El código debe compilar sin errores.
2. La navegación List → Detail debe funcionar.
3. La pantalla de detalle debe mostrar la información del país seleccionado.
4. El patrón MVI debe estar implementado en el detalle.

---

## Contacto

Ante cualquier duda técnica sobre el desafío o problemas con el proyecto base, consultar al evaluador presente en la sesión.
