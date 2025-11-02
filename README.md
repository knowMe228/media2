# Coffee Database Application

This Android application implements a coffee database according to variant 18 of Laboratory Work #5.

## Features

- SQLite database to store coffee information
- Fields: Brand (String), Packaging (String: "пакет" or "стекло"), Mass (int in grams), Price (int in rubles)
- 8 initial records of coffee data
- CRUD operations: Add, Delete, Get by ID, Update
- Dynamic search by brand
- Display all records in RecyclerView
- Additional queries:
  1. Display brands in order of increasing price
  2. Display brands separately by packaging type (packet/glass)
  3. Display brands with mass ≥150g and price ≤200 rub
  4. Display brands in alphabetical order

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/coffeedatabase/
│   │   ├── Coffee.java          - Model class
│   │   ├── DatabaseHandler.java - SQLiteOpenHelper implementation
│   │   ├── MainActivity.java    - Main activity
│   │   └── CoffeeAdapter.java   - RecyclerView adapter
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml  - Main layout
│   │   │   └── coffee_item.xml    - RecyclerView item layout
│   │   └── values/
│   │       └── strings.xml
│   └── AndroidManifest.xml
├── build.gradle
├── ...
```

## How to Import into Android Studio

1. Open Android Studio
2. Select "Open an existing Android Studio project" 
3. Navigate to this project folder and select it
4. Android Studio will automatically detect it as a Gradle project
5. Wait for Gradle sync to complete

## Functionality

- The main screen displays a student name ("Иванов И.И."), a RecyclerView showing all coffee entries, a text area for results, and buttons for different queries.
- Each button triggers a different database query and updates both the results text and the RecyclerView content.
- Initial test data is automatically inserted when the database is created.