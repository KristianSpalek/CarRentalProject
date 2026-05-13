# 🚗 Vehicle Rental System

This was my **first Java project**, developed as a semester assignment for the Object-Oriented Programming course at the **University of Žilina**. It is a robust command-line application designed to manage a vehicle rental fleet.

## 📋 Project Description
The application simulates a real-world rental business where users can register, browse a diverse fleet of vehicles (cars, motorbikes, bicycles), and manage rentals. It focuses on correct data validation and persistent storage of the system's state.

## 🚀 Key Features
* **Diverse Fleet Management:** Supports combustion engine vehicles and electric vehicles (EVs) with specific attributes like fuel level or battery percentage.
* **Complex Rental Logic:** Automated calculation of rental costs based on duration (hours or days) and vehicle type.
* **Persistent Storage:** Full implementation of **Java Serialization**. The entire state (Garage and Customer Database) is saved to and loaded from `.dat` files.
* **Interactive Console Menu:** User-friendly CLI with validation to prevent illegal operations (e.g., renting an already rented vehicle).

## 🛠 Technical Skills Demonstrated
* **OOP Architecture:** Deep use of inheritance with an abstract `Vehicle` class and specialized subclasses.
* **Interfaces:** Use of interfaces (e.g., `ElectricVehicle`, `FuelVehicle`) to handle shared behaviors across different categories.
* **Collections & Searching:** Managing and filtering object arrays to find available vehicles or specific customers.
* **Documentation:** The code is fully documented using **Javadoc**.

## 💻 Technologies
* **Language:** Java
* **Storage:** Binary Serialization (.dat files)
* **Environment:** Console/Terminal

---
*My very first step into the world of Java and Object-Oriented Programming.*
