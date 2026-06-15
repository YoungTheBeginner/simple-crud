# Simple Java SQLite CRUD

This is a small console app that stores books in a local SQLite database.

## What it does

- Creates the database automatically on first run
- Lets you add, list, update, and delete book records
- Uses plain Java and JDBC, so it stays simple to run on Windows

## Requirements

- JDK 25 or newer
- Internet access the first time you run the build script, so it can download the SQLite JDBC driver
- The build script also downloads SLF4J jars required by the driver

## Run on Windows

```powershell
.\build.ps1
.\run.ps1
```

The database file is stored at `data/simplecrud.db`.

## Project layout

- `src/com/example/simplecrud/App.java` - console menu
- `src/com/example/simplecrud/Database.java` - SQLite connection helper
- `src/com/example/simplecrud/Book.java` - data model
- `src/com/example/simplecrud/BookRepository.java` - database access layer
