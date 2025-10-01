# Calculadora Kotlin - Android

Este proyecto es una **calculadora completa** desarrollada en **Kotlin** para Android.  
Permite realizar operaciones aritméticas básicas y algunas funcionalidades adicionales como cambio de signo y manejo de decimales.  


## Características principales 

- Operaciones básicas: `+`, `-`, `X`, `/`  
- Cambio de signo (+/-)  
- Manejo de decimales  
- Borrado de último dígito (`Borrar`)  
- Limpiar pantalla actual (`CE`) y todo (`AC`)  
- Mantiene el resultado para operaciones encadenadas  
- Manejo de errores, por ejemplo **división por cero**  

## Estructura del código

- `MainActivity.kt` → lógica principal y manejo de botones.  
  - Variables de estado: `numeroPantalla`, `numeroPrevio`, `operador`, `esperandoSegundoNumero`.  
  - Métodos para cada tipo de interacción:  
    - `onNumeroClick` → ingreso de números  
    - `onOperandoClick` → operaciones (+, -, X, /)  
    - `onCambioSignoClick` → cambiar signo  
    - `onBorrarClick` → borrar último dígito  
    - `onCEClick` → limpiar pantalla actual  
    - `onACClick` → limpiar todo  
    - `onDecimalClick` → añadir decimal  
    - `onIgualClick` → calcular resultado  
- `activity_main.xml` → interfaz de usuario (botones, TextView para resultados)


## To-Do

- [ ] Mejorar interfaz visual: colores, tipografía, animaciones  
- [ ] Agregar funcionalidad de **memoria** (`M+`, `M-`, `MR`, `MC`)  
- [ ] Añadir tests unitarios para asegurar la correcta operación de cada función  
- [ ] Optimizar código separando la lógica en clases auxiliares  
