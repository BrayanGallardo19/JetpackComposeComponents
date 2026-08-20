# 🎨 Jetpack Compose Components

Catálogo navegable de componentes básicos de UI construido con **Jetpack Compose** y **Material 3**, pensado como referencia práctica de los elementos fundamentales de la interfaz en Android.

---

## 🎯 Objetivo del proyecto

Este proyecto reúne, en una sola app, ejemplos funcionales de los componentes de UI más usados en Jetpack Compose (texto, íconos, botones, campos de entrada, selección, imágenes, scroll, etc.), navegables desde una pantalla de inicio a modo de índice. Sirve como:

- Referencia rápida de sintaxis y uso de cada componente
- Base para practicar Navigation Compose y arquitectura simple con Compose
- Punto de partida para nuevos proyectos Android con Compose

---

## 📱 Componentes incluidos

Desde la pantalla `Home` se navega a una pantalla dedicada por cada componente:

| Componente | Pantalla |
|---|---|
| Texto | `TextScreen` |
| Íconos | `IconsScreen` |
| Scroll | `ScrollScreen` |
| Botones | `ButtonsScreen` |
| Campo de texto | `TextFieldScreen` |
| Checkbox | `CheckBoxScreen` |
| Switch | `SwitchScreen` |
| RadioButton | `RadioButtonScreen` |
| Imagen | `ImageScreen` |

---

## 🛠️ Stack técnico

| Categoría | Detalle |
|---|---|
| Lenguaje | Kotlin 2.2.20 |
| UI Toolkit | Jetpack Compose (BOM 2025.10.01) |
| Sistema de diseño | Material 3 |
| Navegación | Navigation Compose 2.9.5 |
| Íconos | Material Icons Extended 1.7.8 |
| Arquitectura | `ComponentActivity` + `NavHost` con rutas por pantalla |
| Min SDK / Target SDK | 24 / 36 |
| Build system | Gradle (Kotlin DSL) + AGP 8.13.0 |

---

## 🗂️ Estructura del proyecto

```
app/src/main/java/com/example/componentsjetpackcompose/
├── MainActivity.kt              # Entry point, monta el NavHostController
├── NavHostController.kt         # Definición de rutas de navegación
├── itemComponent.kt             # HomeScreen: listado/índice de componentes
├── components/                  # Una pantalla Composable por componente de UI
│   ├── TextScreen.kt
│   ├── IconsScreen.kt
│   ├── ScrollScreen.kt
│   ├── ButtonsScreen.kt
│   ├── TextFieldScreen.kt
│   ├── CheckBoxScreen.kt
│   ├── SwitchScreen.kt
│   ├── RadioButtonScreen.kt
│   └── ImageScreen.kt
└── ui/theme/                    # Color, tipografía y tema de la app
```

---

## ▶️ Cómo ejecutar el proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/BrayanGallardo19/JetpackComposeComponents.git
   ```
2. Ábrelo en **Android Studio** (versión reciente, compatible con AGP 8.13 y Kotlin 2.2.20).
3. Sincroniza Gradle y ejecuta en un emulador o dispositivo físico con **Android 7.0 (API 24)** o superior.

---

## 👤 Autor

**Brayan Gallardo**
