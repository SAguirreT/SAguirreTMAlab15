# AvisosCampus

Aplicación Android profesional desarrollada en Kotlin utilizando Jetpack Compose, Material 3, Navigation Compose y la arquitectura MVVM + Repository. AvisosCampus cuenta con **navegación real entre 8 pantallas independientes**, permitiendo gestionar permisos, canales de notificación, avisos inmediatos, recordatorios con cuenta regresiva circular animada, receptores dinámicos de modo avión y cargador, y un historial persistente con filtros avanzados.

## Tecnologías utilizadas
- **Kotlin** y Corrutinas (ViewModel / viewModelScope)
- **Jetpack Compose** y **Navigation Compose** (`NavHost`, `NavController`) con pantallas independientes
- **Material 3** con identidad visual corporativa azul (`#176AA5`, `#124D78`, `#328BC1`, `#F4F9FF`)
- **Preferences DataStore** para persistencia local del historial
- **Notificaciones Avanzadas**: NotificationCompat, BigTextStyle, canales con IMPORTANCE_DEFAULT e IMPORTANCE_HIGH

## Estructura de paquetes
```text
com.tecsup.avisoscampus/
├── AvisosApp.kt
├── MainActivity.kt
├── model/
│   └── Modelos.kt
├── data/
│   ├── AvisosRepository.kt
│   └── AvisosRepositoryDataStore.kt
├── notificacion/
│   └── Notificador.kt
├── receiver/
│   ├── ModoAvionReceiver.kt
│   └── CargadorReceiver.kt
├── viewmodel/
│   ├── AvisosViewModel.kt
│   └── AvisosViewModelFactory.kt
└── ui/
    ├── PantallaInicio.kt
    ├── PantallaPermisos.kt
    ├── PantallaCanales.kt
    ├── PantallaAvisos.kt
    ├── PantallaRecordatorio.kt
    ├── PantallaModoAvion.kt
    ├── PantallaCargador.kt
    ├── PantallaHistorial.kt
    └── theme/
```

## Arquitectura de Navegación y MVVM
- **Navigation Compose (`NavHost`)**: 8 pantallas independientes con rutas de navegación dedicadas, encabezado y botón para regresar.
- **ViewModel Compartido**: `AvisosViewModel` compartido entre todas las pantallas.
- **Ejecución en segundo plano**: Los temporizadores de recordatorios y los receptores de difusión (`BroadcastReceiver`) se mantienen activos en el nivel raíz (`MainActivity`) para no interrumpirse al navegar entre pantallas.

## Capturas reales
![Inicio](capturas/01-inicio.png)
![Permisos](capturas/02-permisos.png)
![Recordatorio](capturas/03-recordatorio.png)
![Historial](capturas/04-historial.png)

## Para pensar
1. **¿Por qué una notificación necesita un canal y un permiso? ¿Qué pasa si falta cada uno?**  
   *Respuesta:* El canal (Android 8+) agrupa y permite al usuario configurar la importancia y sonido de las notificaciones de la app. El permiso `POST_NOTIFICATIONS` (Android 13+) protege al usuario contra notificaciones no deseadas. Si falta el canal, en versiones modernas las notificaciones no se emitirán. Si falta el permiso, la app no tendrá autorización del sistema para mostrar notificaciones.

2. **¿Por qué el ViewModel emite un evento y no muestra la notificación él mismo?**  
   *Respuesta:* Para respetar el principio de separación de responsabilidades de MVVM. El ViewModel no debe contener referencias a `Context`, `NotificationManager` nor vistas, lo que permite probar la lógica de negocio de forma limpia sin depender del entorno de Android.

3. **¿Qué pasa si usas el mismo id en dos notificaciones?**  
   *Respuesta:* La segunda notificación sobrescribirá o actualizará la primera en lugar de aparecer como una nueva notificación separada en el panel.

4. **¿Por qué onReceive debe ser corto y por qué hay que quitar el receptor al salir?**  
   *Respuesta:* `onReceive` se ejecuta en el hilo principal (Main Thread) y si realiza operaciones pesadas puede causar ANR (Application Notifying Responding). Quitar el receptor (`unregisterReceiver` en `onDispose`) evita fugas de memoria (memory leaks) y consumo innecesario de recursos.

5. **¿En qué casos usarías una notificación local y en cuáles una push de Firebase?**  
   *Respuesta:* Usarías notificaciones locales para eventos generados por la misma app (como temporizadores, alarmas, recordatorios internos o cambios de conectividad local). Usarías notificaciones push de Firebase para eventos que provienen de un servidor remoto (mensajes de chat, alertas generales enviadas a múltiples usuarios, etc.).
