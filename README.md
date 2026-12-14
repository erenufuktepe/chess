# Chess Game

A simple desktop chess application built with Java 21 and Swing.
The game supports legal move validation, turn-based play, and check/checkmate detection.

# Features

* Graphical chessboard built with Swing
* Legal move validation for all pieces: a move that leaves your own king in check is never offered
* Castling, en passant and pawn promotion (choose queen, rook, bishop or knight)
* Turn tracking
* Check, checkmate and stalemate detection, shown above the board

Not implemented: draws by the fifty-move rule, threefold repetition or insufficient material.

# Requirements

* Java 21 or later
* Maven 3.9+ (or any Java IDE that imports `pom.xml`, e.g. IntelliJ IDEA, Eclipse, NetBeans)

# Layout

* `src/` - application code (`model`, `controller`, `view`) and piece images in `src/assets/`
* `tests/` - JUnit 5 tests, mirroring the `src/` packages; shared board helpers live in `tests/support/BoardFixture.java`

# Run

```
mvn compile exec:java
```

# Tests

```
mvn test
```
