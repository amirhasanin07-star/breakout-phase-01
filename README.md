Breakout - Phase 1

==================



A Java implementation of the classic Breakout arcade game built for the

Advanced Programming course (Phase 1).





Requirements & Tech Stack

-------------------------

- Java: JDK 21 (uses JDK 21 features such as Math.clamp)

- Graphics: Swing + ACM Graphics Library (acm.jar)



Note: This project uses Swing + ACM running on JDK 21 instead of Java 11.

Make sure acm.jar is included on the classpath when compiling and running.






Project Structure

-----------------

The project follows an MVC layout:



src/

  app/

    BreakoutApp.java         - Entry point (GraphicsProgram setup and focus handling)

  config/

    GameConstants.java       - Window size, speeds, brick grid, and HUD constants

  model/

    Ball.java                - Ball position, velocity, launch, and movement

    Paddle.java              - Paddle position and clamped horizontal movement

    Brick.java               - Brick coordinates, points, and destroyed state

    GameState.java           - Game states (READY, RUNNING, PAUSED, GAME_OVER, VICTORY)

  controller/

    GameEngine.java          - 60 Hz Swing Timer loop, keyboard input, and state updates

    CollisionHandler.java    - Wall bounces, angled paddle reflection, and AABB brick hits

  view/

    BreakoutCanvas.java      - Renders the board, bricks, paddle, ball, HUD, and messages

  storage/

    HighScoreStorage.java    - Interface for loading and saving high scores

    InMemoryScoreStorage.java - In-memory high score implementation for Phase 1




