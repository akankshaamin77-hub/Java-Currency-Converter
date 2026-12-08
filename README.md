
# 💱 Java Currency Converter

A web-based Currency Converter developed as an Object-Oriented Programming (OOPJ) microproject.

## Project Description

This application allows users to convert amounts between four currencies using live exchange rates fetched from the Frankfurter API.

## Technologies Used

- Java 17
- HTML
- CSS
- JavaScript
- Frankfurter Exchange Rate API

## Features

- Live exchange rate conversion
- Supports INR, USD, EUR and GBP
- All 12 currency conversion directions
- Conversion history (latest 10 conversions)
- Reset functionality
- Responsive user interface
- Input validation and error handling

## Project Structure

```text
CurrencyConverter/
├── Main.java
├── CurrencyConverter.java
├── Server.java
├── README.md
└── web/
    ├── index.html
    ├── style.css
    └── script.js
```

## How to Run

1. Install Java JDK 17 or later.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Compile the project:

```bash
javac --add-modules jdk.httpserver Main.java CurrencyConverter.java Server.java
```

5. Start the web server:

```bash
java --add-modules jdk.httpserver Server
```

6. Open your browser and visit:

http://localhost:8080

An internet connection is required to fetch exchange rates.

## API Used

Frankfurter API: https://api.frankfurter.dev/

No API key is required.

## Important Notes

- Exchange rates are reference rates provided by the API, not live trading prices.
- Conversion history is temporary and stores the latest 10 conversions in the current webpage session.
- The project does not currently use a database or user accounts.

## Developed For

Object-Oriented Programming Using Java (OOPJ) – Microproject.
