# Chess Game

A desktop chess game built with **Java** and **Swing**, organized using the **MVC architecture**.

This project started as an object-oriented programming class assignment and was later refactored from Portuguese to English to improve structure and readability.

## Features

- Play chess on a graphical board
- Piece movement validation
- Highlight available moves when selecting a piece
- Winner dialog when a king is captured
- Background music and piece images
- MVC project organization

## Tech Stack

- Java
- Java Swing
- Object-Oriented Programming (OOP)
- MVC Architecture

## Project Structure

- `src/chess/model` → chess rules and pieces
- `src/chess/controller` → move and turn control
- `src/chess/view` → graphical interface

## Run

### Compile

```powershell
javac -d bin -cp resources (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

### Start

```powershell
java -cp "bin;resources" chess.Main
```

## Future Improvements

- Check and checkmate detection
- Castling
- En passant
- Pawn promotion
- Move history