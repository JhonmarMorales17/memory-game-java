# Memory Game - Juego de Memoria

![Java](https://img.shields.io/badge/Java-17%2B-blue)
![Swing](https://img.shields.io/badge/GUI-Swing-orange)
![Architecture](https://img.shields.io/badge/Architecture-MVC-green)

**Autor:** Jhonmar Morales 
**Cédula:** 31607934  

## 📋 Descripción del Proyecto

Este proyecto consiste en un juego de memoria clásico desarrollado completamente en Java utilizando la librería Swing para la interfaz gráfica. Fue desarrollado como trabajo individual para demostrar el dominio de los conceptos de programación orientada a objetos, patrones de diseño y desarrollo de interfaces gráficas.

El objetivo del juego es simple pero desafiante: encontrar todas las parejas de cartas iguales en el tablero, utilizando la menor cantidad de intentos y en el menor tiempo posible. Cada partida representa un reto para tu memoria y concentración.

## Características Implementadas

### **Funcionalidades del juego:**
- **3 niveles de dificultad:** Fácil (4x4), Medio (6x6), Difícil (8x8)
- **Sistema de puntuación inteligente** que considera tiempo e intentos
- **Ranking de mejores puntuaciones** persistente en archivo
- **Temporizador en tiempo real** con formato mm:ss
- **Contador de intentos** y parejas encontradas
- **Interfaz visual atractiva** con efectos y colores
- **Animaciones** al voltear y emparejar cartas
- **Completamente funcional** en Windows, Linux y macOS

## Arquitectura del Proyecto (MVC)

Como parte de los requerimientos de la asignatura, implementé completamente el patrón Modelo-Vista-Controlador:

### **Modelo (Lógica del Juego)**
- `Card.java` - Representa cada carta individual con su estado
- `GameModel.java` - Contiene toda la lógica y reglas del juego
- `Score.java` - Maneja el sistema de puntuaciones y ranking

### **Vista (Interfaz Gráfica)**
- `CardButton.java` - Botones personalizados para las cartas
- `GameView.java` - Ventana principal con todos los componentes
- `ScoreDialog.java` - Ventana emergente para mostrar el ranking

### **Controlador (Coordinación)**
- `GameController.java` - Conecta la vista con el modelo, maneja eventos
- `MemoryGame.java` - Clase principal que inicia la aplicación

## Cómo Ejecutar el Juego

### **Requisitos previos:**
- Tener Java JDK 8 o superior instalado
- Descargar o clonar el proyecto completo

### **Para ejecutar:**

1. **Abrir la terminal** en la carpeta del proyecto:
```bash
cd C:\Users\Usuario\Desktop\memory_game
```

2. **Compilar todos los archivos Java:**
```bash
javac -d bin src/*.java
```

3. **Ejecutar el juego:**
```bash
java -cp bin MemoryGame
```
**(esto es en caso de que el juego no se ejecute por el boton de ejecutar en VScode)**

## Instrucciones de Juego

### **Para comenzar a jugar:**
1. Selecciona un nivel de dificultad (Fácil, Medio o Difícil)
2. Haz clic en el botón "Nuevo Juego"
3. ¡Comienza a buscar parejas!

### **Cómo jugar:**
1. **Haz clic** en una carta para voltearla
2. **Haz clic** en otra carta para intentar formar una pareja
3. **Si coinciden:** Las cartas permanecerán visibles
4. **Si no coinciden:** Se voltearán después de 1.5 segundos
5. **Continúa** hasta encontrar todas las parejas

### **Consejos para ganar:**
- Intenta memorizar la posición de las cartas
- Comienza por las esquinas y bordes
- Cuanto menos intentos uses, mayor será tu puntuación
- El tiempo es importante, pero la precisión también cuenta

### **Sistema de puntuación:**
Tu puntuación final se calcula considerando:
- **Parejas encontradas** (base de la puntuación)
- **Tiempo utilizado** (más rápido = más puntos)
- **Precisión** (menos intentos fallidos = más puntos)

## Lo que Aprendí con este Proyecto

Este trabajo me permitió aplicar y consolidar varios conceptos importantes:

1. **Patrón MVC:** Separación clara de responsabilidades
2. **Java Swing:** Desarrollo de interfaces gráficas de escritorio
3. **Programación Orientada a Objetos:** Clases, herencia, polimorfismo
4. **Manejo de eventos:** ActionListeners y temporizadores
5. **Persistencia de datos:** Guardar y cargar puntuaciones
6. **Control de versiones:** Uso profesional de Git
7. **Documentación:** Explicar claramente el código a otros

**¡Gracias por probar mi juego de memoria!**  
Espero que disfrutes jugando tanto como yo disfruté programándolo.

**Jhonmar Morales**  
**C.I. 31607934**  