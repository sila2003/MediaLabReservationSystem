MediaLab Reservation System

Project Overview

MediaLab Reservation System is a console-based Java application developed as a summary assignment for the Object-Oriented Programming (PGO) course. The purpose of the project is to simulate a small reservation management system used by a university MediaLab where students can borrow equipment required for academic and multimedia projects.

The application supports the complete reservation workflow, including viewing available equipment, creating reservations, returning borrowed equipment, calculating rental costs, managing loyalty points, and generating summary reports. The project was designed to demonstrate practical use of object-oriented programming concepts rather than to create a large commercial application.

Object-Oriented Design

The project follows the fundamental principles of object-oriented programming. Responsibilities are divided between multiple classes, each responsible for a specific part of the system. The solution demonstrates encapsulation, abstraction, inheritance, polymorphism, interfaces, composition, collections, and separation of business logic from user interaction.

All class attributes are private and are accessed through methods, ensuring proper encapsulation and protection of object state. Business operations such as reservation creation and equipment return are handled by dedicated service classes instead of being placed directly in the Main class.

Application Functionality

After startup, the application automatically creates sample students and equipment. The user interacts with the system through a console menu.

The available operations include:

Displaying all students

Displaying all equipment together with availability information

Creating new reservations

Returning equipment

Displaying active reservations

Generating reports with completed reservations and revenue statistics

Exiting the application

The application validates user input and displays meaningful error messages when invalid data is entered.

Examples of validation include:

Checking whether a student exists

Checking whether equipment exists

Checking whether equipment is currently available

Checking whether the rental period is between one and fourteen days

Checking whether a reservation exists before returning equipment

Class Responsibilities

Main

The Main class serves as the entry point of the application. It creates sample data, initializes required objects, displays the console menu, and handles user interaction. All business operations are delegated to ReservationService, keeping Main clean and easy to understand.

Student

The Student class represents a university student. It stores the student identifier, full name, group name, and loyalty points accumulated through completed reservations. The class also provides methods for retrieving information and updating loyalty points.

Equipment

Equipment is an abstract base class representing all equipment available in the MediaLab. It contains common properties such as identifier, name, daily rental price, and availability status. The class defines the abstract method calculateDailyPrice(), which must be implemented by all subclasses.

LaptopSet

LaptopSet extends Equipment and represents a laptop equipment package. The rental price depends on hardware characteristics. Additional charges are applied if the laptop includes a docking station or contains at least 32 GB of RAM.

CameraKit

CameraKit extends Equipment and represents a camera equipment package. The rental price depends on the number of lenses included in the kit and whether a tripod is available.

Reservation

Reservation represents the relationship between a student and a borrowed equipment item. The class stores information about the reservation identifier, selected student, selected equipment, rental duration, and reservation status. It is also responsible for calculating the total reservation cost using a discount policy.

ReservationService

ReservationService contains the main business logic of the system. It manages reservation creation, reservation validation, equipment returns, equipment availability updates, loyalty point calculations, and report generation. This class acts as the central coordinator of the application's functionality.

LoyaltyDiscountPolicy

This class implements the DiscountPolicy interface. Its responsibility is to apply a 10% discount when a student has at least 100 loyalty points.

ReservationStatus

ReservationStatus is an enumeration describing the current state of a reservation. The possible values are ACTIVE, RETURNED, and CANCELLED.

Interfaces

Displayable

Displayable defines a common contract for objects that can provide a readable text representation for console output. The method getDisplayText() returns a formatted description of the object.

This interface is implemented by:

Equipment

Reservation

Using the interface allows different object types to be displayed through a common mechanism.

DiscountPolicy

DiscountPolicy defines a strategy for calculating discounts applied to reservation costs. Instead of hardcoding discount calculations inside the Reservation class, the project uses an interface-based approach that allows different discount strategies to be introduced in the future.

The interface is implemented by LoyaltyDiscountPolicy.

Inheritance

Inheritance is demonstrated through the relationship between Equipment and its subclasses.

Equipment serves as the abstract parent class.

LaptopSet extends Equipment.

CameraKit extends Equipment.

This approach avoids code duplication and allows all equipment types to share common properties and behavior while implementing their own price calculation logic.

Polymorphism

Polymorphism is demonstrated during daily price calculation.

The application stores LaptopSet and CameraKit objects in a single List<Equipment> collection. Although all objects are referenced through the Equipment type, Java automatically calls the correct overridden calculateDailyPrice() method depending on the actual object type.

For example, a LaptopSet calculates its price based on RAM and docking station availability, while a CameraKit calculates its price based on lens count and tripod availability. The ReservationService class can work with Equipment objects without knowing their exact subtype.

This is the primary example of practical polymorphism in the project.

Collections

The application uses ArrayList collections to store students, equipment, and reservations. Collections allow dynamic management of objects and make it possible to search, display, and process data efficiently.

Sample Data

The system automatically creates sample students and equipment at startup.

Sample students include:

Anna Kowalska

Marek Nowak

Julia Zielinska

Sample equipment includes:

Lenovo ThinkPad Lab

Dell XPS Demo

Sony Content Kit


Canon Interview Kit

Report Functionality

The reporting functionality allows the user to display completed reservations, calculate total revenue generated from returned equipment, and identify the student with the highest number of loyalty points.

This information provides a simple overview of MediaLab activity and demonstrates processing data stored in collections.

Conclusion

The MediaLab Reservation System successfully demonstrates the most important concepts of object-oriented programming in Java. The project combines classes, objects, inheritance, polymorphism, interfaces, encapsulation, and collections in a practical scenario while maintaining a clear separation of responsibilities and readable program structure.
