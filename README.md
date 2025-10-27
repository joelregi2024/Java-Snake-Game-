# 🐍 Java Snake Game

A complete, classic 2D Snake game built in Java using the Swing library.

This project is a single-file application that demonstrates core game development principles, including a game loop, keyboard input, rendering, and collision detection.

## 📸 Screenshot

(Important: Add a screenshot of your game running here!)

![A screenshot of the Snake game in action, showing the snake, an apple, and the game area.](path/to/your/screenshot.png)

## 🎮 How to Play

* **Arrow Keys:** Use the **Up, Down, Left, and Right** arrow keys to control the snake.
* **Goal:** Eat the red "apples" to grow longer.
* **Game Over:** The game ends if you run into the walls or into the snake's own body.

## ✨ Features

* **Classic Gameplay:** The original, simple, and addictive Snake mechanics.
* **Game Loop:** Uses a `java.util.Timer` for a smooth, consistent game speed.
* **2D Graphics:** Renders the game on a grid using `JPanel` and `Graphics`.
* **Collision Detection:** Checks for collisions with the walls and the snake's own tail.
* **Score:** The snake's length (and the number of apples eaten) acts as the score.
* **Single-File:** The entire game is contained in one `.java` file.

## 🚀 How to Run

You only need a **Java Development Kit (JDK) 8 or later**.

1.  **Save the Code:**
    Save the code below as `SnakeGame.java`.

2.  **Compile and Run (Option A):**
    Open your terminal, navigate to the folder, and run:
    ```sh
    javac SnakeGame.java
    java SnakeGame
    ```

3.  **Run Directly (Option B - JDK 11+):**
    If you have JDK 11 or later, you can run the file directly:
    ```sh
    java SnakeGame.java
    ```

## 🛠️ Core Concepts

This project is a great example of:
* **Object-Oriented Programming (OOP):** Using classes to manage the game window and game panel.
* **Java Swing:** Using `JFrame` for the window and `JPanel` for the game screen.
* **Event Handling:** Using `KeyAdapter` to capture keyboard input.
* **2D Rendering:** Drawing shapes (snake, apple) on the screen with the `Graphics` object.
* **Game Loop:** Using a `Timer` to repeatedly update the game state and redraw the screen.
* **Data Structures:** Using an `ArrayList` to store the coordinates of the snake's body.
