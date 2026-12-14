# Toolbar + NavigationView + Fragments (Tema 8)

Aplicación Android en **Kotlin (Views + XML)** con una sola `MainActivity` que contiene
**MaterialToolbar + DrawerLayout + NavigationView + Jetpack Navigation**: siete destinos
principales cambian el fragment, el título de la barra y la opción resaltada del panel;
`DetalleFragment` es un destino secundario que se alcanza con una acción y muestra la
flecha **Up**. Incluye además la demostración del sílabo *«Generación del Menú Dinámico
NavigationView»* (menú creado en tiempo de ejecución con `menu.add()`).

> Práctica del **Tema 8** – UTEQ, docente **Cristian Zambrano Vega** – Aplicaciones Móviles.
> Paquete: `ec.edu.uteq.tema8` · Nombre: **Mi App UTEQ**

## Objetivo de aprendizaje

- Estructura de dos capas: `DrawerLayout` con el contenido y el panel lateral (`NavigationView`).
- **Jetpack Navigation**: `NavHostFragment`, `nav_graph.xml`, destinos y acciones.
- **`NavigationUI`**: `AppBarConfiguration` (☰ en destinos principales, ↑ en secundarios),
  `setupWithNavController` para la toolbar y para el panel.
- `checkableBehavior="single"`: la opción actual siempre resaltada.
- Botón **Atrás** que cierra el panel primero (diapositiva 20).
- **Insets edge-to-edge**: el contenido y el panel comienzan debajo de la barra de estado.
- *(Extra del sílabo)* menú lateral generado en tiempo de ejecución con `menu.add()`.

## Stack (diapositiva 4)

| Componente | Versión |
|---|---|
| AGP / Gradle | 9.5.1 / 9.6 |
| appcompat | 1.8.0 |
| material | 1.14.0 |
| drawerlayout | 1.2.0 |
| navigation-fragment / navigation-ui | 2.10.2 |
| circleimageview | 3.1.0 |
| minSdk / compileSdk / targetSdk | 24 / 37 / 37 |

## Estructura

```
app/src/main/
├── java/ec/edu/uteq/tema8/
│   ├── MainActivity.kt                 (Toolbar + drawer + NavigationUI + insets)
│   ├── HomeFragment.kt … TikTokFragment.kt   (7 destinos principales)
│   ├── DetalleFragment.kt              (destino secundario con acción)
│   ├── MenuDinamicoActivity.kt         (demo del sílabo: menu.add())
│   └── Fragment1.kt                    (setContent() del sílabo)
├── res/
│   ├── layout/activity_main.xml        (DrawerLayout + Toolbar + NavHost + NavigationView)
│   ├── layout/nav_header.xml           (cabecera UTEQ + CircleImageView)
│   ├── layout/fragment_*.xml           (8 fragments)
│   ├── layout/activity_menu_dinamico.xml + fragment_1.xml
│   ├── menu/drawer_menu.xml            (7 opciones, grupo checkable single)
│   ├── menu/toolbar_menu.xml           (Información / Menú dinámico)
│   ├── navigation/nav_graph.xml        (destinos + acción + startDestination)
│   ├── drawable/ic_*.xml               (iconos vectoriales del panel)
│   └── drawable-nodpi/header_uteq.png + me.png
└── AndroidManifest.xml                 (MainActivity + MenuDinamicoActivity)
```

## Qué recurso XML y qué instrucción Kotlin produce cada cambio visible

*(Requisito de entrega de la diapositiva 25)*

- **`activity_main.xml` → `setContentView(R.layout.activity_main)`** – crea la estructura
  de dos capas (`LinearLayout main_content` + `NavigationView`). *Visible:* el panel
  lateral se desliza por encima del contenido.
- **`MaterialToolbar` (`@id/toolbar`) → `NavigationUI.setupWithNavController(toolbar,
  navController, config)`** – sincroniza barra y navegación. *Visible:* la barra muestra
  el título del destino actual («Inicio», «Clientes», …) y el icono ☰.
- **`AppBarConfiguration(setOf(homeFragment … tiktokFragment), drawerLayout)`** – declara
  los siete destinos principales del panel. *Visible:* en esos destinos aparece ☰; en
  `DetalleFragment` aparece la flecha **Up** («Navigate up»).
- **`drawer_menu.xml` (`<group android:checkableBehavior="single">`) →
  `NavigationUI.setupWithNavController(navView, navController)`** – vincula cada opción
  con su destino. *Visible:* al cambiar de pantalla se resalta la opción correcta
  (`checked="true"`), sin duplicados.
- **`nav_graph.xml` (`app:startDestination="@id/homeFragment"`) →** el `NavHostFragment`
  instala el gráfico. *Visible:* al abrir la app se ve **Inicio** automáticamente.
- **`nav_graph.xml` (`action_clientes_to_detalle`) →
  `findNavController().navigate(R.id.action_clientes_to_detalle)`** – la acción del botón
  `btn_detalle`. *Visible:* «Ver Detalles» abre `DetalleFragment` y la toolbar cambia a ↑.
- **`OnBackPressedCallback` + `drawer.addDrawerListener` (diapositiva 20) →**
  `drawer.closeDrawer(GravityCompat.START)`. *Visible:* con el panel abierto, Atrás
  cierra el panel en lugar de salir de la app.
- **`ViewCompat.setOnApplyWindowInsetsListener` sobre `main_content` y `nav_view`
  (diapositiva 24) → `v.setPadding(bars.left, bars.top, …)`** con
  `systemBars() or displayCutout()`. *Visible:* la toolbar arranca en y=63 px y la
  cabecera UTEQ del panel también (nada queda oculto tras el reloj).
- **`nav_header.xml` (`app:headerLayout`) + `CircleImageView` (`app:civ_border_*`) →**
  inflado automático por el `NavigationView`. *Visible:* cabecera con fondo UTEQ, foto
  circular y el nombre «Castro Kevin».
- **`toolbar_menu.xml` → `toolbar.inflateMenu(R.menu.toolbar_menu)` +
  `setOnMenuItemClickListener`** – acciones del desbordamiento. *Visible:* «Información»
  muestra el Toast *«Mi App»*; «Menú dinámico» abre la demo del sílabo.
- **Demo del sílabo: `menu.add(Menu.NONE, i, i, "Item ID: " + i)` en bucle + `setIcon()` →
  `navView.setNavigationItemSelectedListener(this)` → `fragment.setContent(...)`** –
  menú generado en tiempo de ejecución. *Visible:* aparecen «Item ID: 1 … 10», al tocar
  uno el fragment muestra *«Contenido del Item N»* y el título de la toolbar se actualiza.

## Pantallas y flujo de navegación (evidencias)

Todas las imágenes se capturaron en el emulador **API 37 (1080×2400)** con la app
compilada desde este código. Verificación semántica adicional con `uiautomator dump`
(textos, `content-desc` y estado `checked` de cada nodo).

### 1. Abrir la app → Inicio visible automáticamente

![Inicio: toolbar con título Inicio y el fragment INICIO centrado en pantalla](docs/capturas/01_inicio.png)

*`nav_graph.xml` con `startDestination="@id/homeFragment"` – texto visible: «Inicio» / «INICIO».*

### 2. Abrir menú ☰ → cabecera, iconos y opción actual resaltada

![Menú lateral abierto: cabecera UTEQ con foto y nombre Castro Kevin, e Inicio, Clientes, Productos, Noticias UTEQ, Revistas UTEQ, Videos UTEQ y TikTok UTEQ](docs/capturas/02_drawer_abierto.png)

*`drawer_menu.xml` + `headerLayout="@layout/nav_header"` – los siete destinos con icono,
«Inicio» resaltado. La cabecera comienza debajo de la barra de estado (insets).*

### 3. Cada destino principal cambia el fragment, el título y la opción seleccionada (Clientes)

![Clientes: toolbar con título Clientes, contenido CLIENTES y botón Ver Detalles](docs/capturas/03_clientes.png)

*Toqué «Clientes» en el panel → `clientesFragment` reemplaza el fragment y actualiza el título.*

### 4. Clientes → Detalle: aparece la flecha Up y la Toolbar permanece

![Detalle del cliente: toolbar con flecha Up (Navigate up) y contenido Detalle del Cliente](docs/capturas/04_detalle.png)

*Botón «Ver Detalles» → `action_clientes_to_detalle`; `AppBarConfiguration` muestra ↑ porque
`detalleFragment` no pertenece al grupo de destinos principales.*

### 5. Volver: Atrás / Up regresa a Clientes y el panel muestra la opción resaltada

![Menú lateral con la opción Clientes resaltada (checked=true)](docs/capturas/05_drawer_clientes.png)

*Tras Atrás desde Detalle, el panel abierto muestra **Clientes** con `checked="true"`
(verificado por `uiautomator`), sin duplicados ni destinos perdidos.*

### 6. Otro destino: Videos UTEQ

![Videos UTEQ: toolbar con título Videos UTEQ y contenido VIDEOS UTEQ](docs/capturas/06_videos.png)

*«Videos UTEQ» → `videosFragment`; el título y el fragment cambian, el panel queda cerrado.*

### 7. Menú de la toolbar (diapositiva 22)

![Menú desbordado de la toolbar con las opciones Información y Menú dinámico](docs/capturas/07_menu_toolbar.png)

*`toolbar_menu.xml` → «Información» lanza el Toast «Mi App»; «Menú dinámico» abre la
demostración del sílabo.*

### 8. Demo del sílabo: menú dinámico generado con `menu.add()`

![Panel de la demo con los items Item ID: 1 a Item ID: 10 creados en tiempo de ejecución](docs/capturas/08_demo_drawer.png)

*Diez opciones creadas en bucle `for (i in 1..10)` con `menu.add()` e ícono `iconmenu`.)*

### 9. Selección de un item dinámico

![Demo: toolbar con título Item ID: 3 y contenido Contenido del Item 3](docs/capturas/09_demo_item.png)

*`onNavigationItemSelected` → `fragment.setContent("Contenido del Item 3")` y
`supportActionBar?.title = item.title`.*

### 10. Rotar pantalla → conservar el destino (sin duplicación)

![Pantalla horizontal (landscape) mostrando Videos UTEQ, mismo destino tras rotar](docs/capturas/10_rotacion.png)

*Rotación a horizontal sobre «Videos UTEQ»: el NavController restaura el estado guardado
(no se reinstala el fragment inicial) – mismo título y mismo fragment; de vuelta a
vertical el estado se conserva.*

## Demo del sílabo: «Generación del Menú Dinámico NavigationView»

El sílabo incluye una técnica complementaria que se implementa como segunda actividad
(**`MenuDinamicoActivity`**, abierta desde «Menú dinámico» en el menú de la toolbar):

1. **Layout `activity_menu_dinamico.xml`** – `DrawerLayout` con `LinearLayout` (toolbar +
   `FrameLayout` `content_frame2`) y un `NavigationView` **sin `app:menu`** (no hay menú
   estático).
2. **`menu.add()` en tiempo de ejecución** – `crearMenuDinamico()` agrega 10 ítems
   (`groupId`, `itemId`, `order`, `title`) con `newItem.setIcon(R.drawable.iconmenu)`.
3. **`Fragment1`** – su `TextView` (`txtMensajeFragment`) se expone con
   `setContent(texto)` y se reemplaza en `content_frame2` con
   `supportFragmentManager.beginTransaction().replace(...)`.
4. **`setNavigationItemSelectedListener(this)`** – captura el clic, actualiza el texto del
   fragment, marca `item.isChecked = true`, cambia el título de la toolbar y cierra el
   panel.

*Nota:* la transacción usa `addToBackStack(null)` (patrón literal del sílabo), por lo
que el primer **Atrás** retira `Fragment1` y el segundo sale de la actividad.

## Cómo ejecutar

1. Abrir el proyecto en Android Studio (AGP 9.5.1, Gradle 9.6).
2. Compilar: `./gradlew assembleDebug` → `BUILD SUCCESSFUL`
   (APK de depuración: `app/build/outputs/apk/debug/app-debug.apk`).
3. Instalar y probar el flujo: `adb install -r app-debug.apk` → abrir **Mi App UTEQ** →
   ☰ → Clientes → «Ver Detalles» → ↑ / Atrás → rotar → menú de la toolbar →
   «Menú dinámico».

## Verificación realizada

- **Compilación:** `gradlew assembleDebug` → `BUILD SUCCESSFUL` (APK de depuración:
  `app/build/outputs/apk/debug/app-debug.apk`, 9 338 864 bytes).
- **Flujo completo** recorrido en el emulador con capturas de las 10 situaciones anteriores;
  estado de cada paso registrado con `uiautomator dump` (textos, descripciones de
  accesibilidad y `checked` de los ítems del panel).
- **Insets:** límites medidos en el dispositivo – toolbar `[0,63][1080,231]`,
  cabecera del panel `[0,63][912,588]` (debajo de la barra de estado de 63 px), foto de
  perfil `[0,299][184,457]` (70×60 dp con margen inferior de 50 dp).
- **Cabecera UTEQ:** recurso `header_uteq.png` reconstruido a partir de la captura del
  docente incluida en la presentación (fondo limpio sin la foto ni el texto quemados).

## Referencias (diapositiva 26)

Documentación oficial – consultada el 11 de diciembre de 2026:

- NavigationUI y componentes de interfaz:
  https://developer.android.com/guide/navigation/integrations/ui
- Navigation y back stack: https://developer.android.com/guide/navigation/backstack
- Versiones de AndroidX Navigation:
  https://developer.android.com/jetpack/androidx/releases/navigation
- Material Components para Android Views:
  https://github.com/material-components/material-components-android/releases
- Versiones estables de AndroidX:
  https://developer.android.com/jetpack/androidx/versions/stable-channel

*Alcance: Android Views + XML + Kotlin. Se mantienen Toolbar, NavigationView y fragments;
Material Views se mantiene para este curso (Compose es una alternativa separada). Las
imágenes de la presentación son capturas reales suministradas por el docente.*

---

Repositorio: https://github.com/CastroKevine2/ToolbarNavigationViewFragments
