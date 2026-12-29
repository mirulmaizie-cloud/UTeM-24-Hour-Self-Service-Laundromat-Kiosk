# UTeM 24-Hour Self-Service Laundromat Kiosk System

A Java Swing desktop kiosk application developed for the Object-Oriented Programming course (Sem 1, 2026/2027). The system simulates a 24-hour self-service laundromat terminal with zero staff intervention.

## Key Features
- **Self-Service Selection:** Washer capacity (10kg/16kg/28kg) & water temperature, dryer cycle duration, and vending detergent/softener packs.
- **Polymorphic Checkout:** Supports DuitNow/TnG E-Wallet QR simulation and Cash/Coin input with real-time change calculation.
- **In-Memory & Local File Persistence:** Manages session records using `ArrayList<LaundryTransaction>`, saves receipts to `receipts.txt`, and exports reports to `transactions.csv`.
- **Interactive UI:** Includes `JMenuBar` (4 menus with submenus & keyboard shortcuts), dual `JToolBar`s, hover mouse events, and secondary windows (`TransactionHistoryFrame` & `MachineStatusDialog`).

## OOP Architecture Highlights
- **Abstraction:** `ServicePanel` abstract class and `Payable` interface.
- **Inheritance:** `WasherPanel`, `DryerPanel`, and `VendingPanel` extend `ServicePanel`; `LaundromatKioskGUI` and `TransactionHistoryFrame` extend `JFrame`.
- **Polymorphism:** Dynamic method dispatch via `ServicePanel[]` array and `Payable` payment implementations.
- **Encapsulation:** Private attributes and controlled getters inside `LaundryTransaction` and panel classes.

## How to Run
```bash
javac src/*.java
java -cp src LaundromatApp
