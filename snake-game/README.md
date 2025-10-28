# Snake Game

This is a simple implementation of the classic Snake game using Java. The game allows players to control a snake that grows in length as it eats food while avoiding collisions with the walls and itself.

## Project Structure

```
snake-game
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── snake
│   │   │               ├── App.java
│   │   │               ├── Game.java
│   │   │               ├── Board.java
│   │   │               ├── Snake.java
│   │   │               └── Direction.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── snake
│                       └── GameTest.java
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Maven

### Running the Game

1. Clone the repository:
   ```
   git clone <repository-url>
   ```

2. Navigate to the project directory:
   ```
   cd snake-game
   ```

3. Build the project using Maven:
   ```
   mvn clean install
   ```

4. Run the application:
   ```
   mvn exec:java -Dexec.mainClass="com.example.snake.App"
   ```

### Game Controls

- Use the arrow keys to control the direction of the snake.
- The game ends if the snake collides with the wall or itself.

### Configuration

Game settings and parameters can be modified in the `src/main/resources/application.properties` file.

### Testing

Unit tests for the game logic can be found in `src/test/java/com/example/snake/GameTest.java`. To run the tests, use:
```
mvn test
```

## Contributing

Feel free to submit issues or pull requests for improvements or bug fixes.

## License

This project is licensed under the MIT License. See the LICENSE file for details.