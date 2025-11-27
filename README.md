# SKY Bank GUI (Java Swing)

Simple front-end Bank Management System UI built using Java Swing.  
This project focuses only on the graphical interface (no database or backend logic).

## Features

- Main dashboard window with bank header and side menu.
- Multiple screens using `CardLayout`:
  - Home screen.
  - New customer / open account form.
  - Deposit form.
  - Withdraw form.
  - Fund transfer form.
  - Demo customer list table.
  - ATM-style screen with buttons and info area.
- Clean layout using Swing components (JFrame, JPanel, JButton, JLabel, JTable, etc.).

## Tech Stack

- Java (JDK 8+)
- Java Swing for GUI
- IntelliJ IDEA / NetBeans / Eclipse (any IDE)

## How to Run

1. Clone this repository:
2. Open the project in your Java IDE.
3. Compile and run the `BankUI.java` file.
4. Use the left side menu to switch between different screens.

## Project Status

- Frontend only (demo).
- No real banking operations, database, or login system.
- Can be extended later with JDBC/MySQL for full Bank Management System.

## Screens (for viva / report)

- Dashboard showing bank name and side menu.
- Customer form for opening a new account.
- Deposit and Withdraw forms.
- Fund transfer form.
- Customer list table (sample data).
- ATM service screen (dummy design).

## Future Enhancements

- Add login for admin / cashier.
- Connect forms with database using JDBC.
- Add validation, transaction history, and PDF/CSV reports.
