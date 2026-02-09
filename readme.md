# Gestor de Catálogo de Vehículos Premium

## Descripción General

Aplicación móvil Android en Kotlin que implementa un sistema CRUD para un catálogo de vehículos de lujo. El flujo principal se apoya en Navigation Component, arquitectura MVVM y Hilt para inyección de dependencias, con un login básico en memoria y un menú lateral.

## Características Principales

- **CRUD completo**: alta, edición, eliminación y listado con RecyclerView.
- **Pantallas por fragmentos**: login, listado, detalle, alta y edición.
- **Navegación estructurada**: Navigation Graph con drawer y toolbar.
- **Carga de imágenes**: integración con Glide para URLs remotas.
- **MVVM + Hilt**: capas separadas, ViewModels y repositorios in-memory.

## Estructura del Proyecto

```
Tema5/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/apptema3danielcazalilla/
│   │   │   ├── App.kt
│   │   │   ├── di/AppModule.kt
│   │   │   ├── data/repository/
│   │   │   │   ├── InMemoryAuthRepository.kt
│   │   │   │   └── InMemoryCocheRepository.kt
│   │   │   ├── domain/model/Coche.kt
│   │   │   ├── domain/repository/
│   │   │   │   ├── AuthRepository.kt
│   │   │   │   └── CocheRepository.kt
│   │   │   ├── domain/usecase/
│   │   │   │   ├── AddCocheUseCase.kt
│   │   │   │   ├── GetCochesUseCase.kt
│   │   │   │   ├── LoginUseCase.kt
│   │   │   │   ├── LogoutUseCase.kt
│   │   │   │   ├── ObserveLoggedUserUseCase.kt
│   │   │   │   ├── RemoveCocheUseCase.kt
│   │   │   │   └── UpdateCocheUseCase.kt
│   │   │   └── presentation/
│   │   │       ├── main/MainActivity.kt
│   │   │       ├── main/MainViewModel.kt
│   │   │       ├── login/LoginFragment.kt
│   │   │       ├── login/LoginViewModel.kt
│   │   │       ├── coches/CochesFragment.kt
│   │   │       ├── coches/CochesViewModel.kt
│   │   │       ├── coches/CocheAdapter.kt
│   │   │       ├── add/AddCocheFragment.kt
│   │   │       ├── add/AddCocheViewModel.kt
│   │   │       ├── edit/EditCocheFragment.kt
│   │   │       ├── edit/EditCocheViewModel.kt
│   │   │       └── details/DetalleCocheFragment.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   ├── fragment_login.xml
│   │   │   │   ├── tienda.xml
│   │   │   │   ├── item_card.xml
│   │   │   │   ├── activity_add_coche.xml
│   │   │   │   ├── activity_edit_coche.xml
│   │   │   │   ├── fragment_detalle_coche.xml
│   │   │   │   └── nav_header.xml
│   │   │   ├── menu/drawer_menu.xml
│   │   │   ├── navigation/nav_graph.xml
│   │   │   └── xml/activity_add_coche_xml_constraintlayout_scene.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/libs.versions.toml
└── readme.md
```

## Especificaciones Técnicas

### Requisitos del Sistema
- **SDK Mínimo**: API 24 (Android 7.0)
- **SDK Objetivo**: API 36 (Android 15)
- **Compatibilidad**: Kotlin 2.0.21, Gradle 8.13.1, JDK 11

### Dependencias Principales
- **AndroidX Core / AppCompat**: base moderna de UI
- **Material Components**: componentes Material 3
- **Navigation Component**: navegación entre fragmentos
- **Lifecycle (LiveData/ViewModel)**: capa MVVM
- **Hilt**: inyección de dependencias
- **Glide 4.12.0**: carga de imágenes
- **ConstraintLayout / MotionLayout**: layouts y animaciones
- **JUnit / Espresso**: tests unitarios e instrumentales

## Flujo de la Aplicación

```
Login
  -> Coches (Listado)
      -> Detalle
      -> Añadir
      -> Editar
```

## Componentes Principales

### MainActivity
Host del `NavHostFragment`, gestiona el Drawer y el Toolbar. Escucha el usuario logueado para mostrarlo en el header.

### Login
Formulario de acceso simple. Si el usuario es válido, navega al listado.

### Coches (Listado)
RecyclerView con acciones de **detalles**, **editar** y **eliminar**, más FAB para añadir.

### AddCoche / EditCoche
Formularios con validación básica (campos obligatorios) y retorno al listado al completar la operación.

### DetalleCoche
Vista informativa con imagen, título y descripción.

## Datos en Memoria

- **Auth**: credenciales en memoria (usuarios de prueba: `admin/admin`, `santi/1234`).
- **Catálogo**: lista inicial con 2 coches (MCLAREN P1 y MCLAREN 720S).
- Los datos se reinician al cerrar la app. Para persistencia real, se recomienda Room.

## Instrucciones de Construcción

### Requisitos Previos
- Android Studio con Kotlin plugin
- JDK 11 o superior
- Gradle Wrapper incluido

### Compilación

```bash
./gradlew clean
./gradlew assembleDebug
./gradlew assembleRelease
```

### Ejecución

```bash
./gradlew installDebug
```

## Permisos

La app usa:

```xml
<uses-permission android:name="android.permission.INTERNET"/>
```

## Testing

```bash
./gradlew test
./gradlew connectedAndroidTest
```

## Mejoras Pendientes

- Persistencia con Room o SQLite.
- Implementar la búsqueda y filtros del drawer.
- Validación robusta de URLs de imagen.
- Mejoras en autenticación (registro/recuperación).

## Información del Proyecto

- **Nombre**: appTema3DanielCazalilla
- **Versión**: 1.0
- **ApplicationId**: com.example.apptema3danielcazalilla

---

**Última actualización**: 2026
**Estado**: Activo y funcional