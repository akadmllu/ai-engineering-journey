# Design Patterns – MANGA Interview Preparation

A practical, implementation-driven learning module for understanding and applying object-oriented design patterns, with a focus on Senior Software Engineer interviews.

## Learning Objectives

- Understand why design patterns exist and which problems they solve.
- Identify situations where a pattern is useful and when it introduces unnecessary complexity.
- Implement patterns using Core Java.
- Understand how Spring Boot and Dependency Injection support pattern-based designs.
- Explain design decisions, trade-offs, and alternatives during LLD interviews.
- Build maintainable, extensible, and testable object-oriented applications.

## Prerequisites

- Core Java and OOP fundamentals.
- Interfaces, abstract classes, inheritance, and composition.
- Collections and exception handling.
- Basic understanding of Maven.
- Basic Spring Boot and Dependency Injection knowledge (for Spring implementations).

## Topics

### Phase 1 – Design Fundamentals

- SOLID principles
- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Dependency Inversion Principle (DIP)
- Composition vs Inheritance
- Coupling and Cohesion
- Programming to interfaces

### Phase 2 – Design Patterns

Patterns will be studied one at a time, with practical use cases.

For each pattern:

1. Understand the problem it solves.
2. Identify when it should and should not be used.
3. Implement it using Core Java.
4. Implement the same use case using Spring Boot, where relevant.
5. Understand the responsibility of every class and component.
6. Add or modify requirements and extend the implementation.
7. Write tests and discuss interview trade-offs.

Planned patterns:

- Strategy
- Factory Method / Simple Factory
- Observer
- Builder
- Decorator
- Adapter
- State
- Other patterns as required by practical use cases.

## Practical Projects

### Project 1 – E-commerce Order and Checkout System

- Order creation and pricing
- Multiple payment methods
- Discount calculation
- Inventory handling
- Notifications
- Invoice generation

Concepts: SOLID, Strategy, Factory, Observer, Dependency Injection.

### Project 2 – Parking Lot Management System

- Vehicle types
- Parking spot allocation
- Pricing
- Ticket generation
- Entry and exit management

Concepts: Composition, Strategy, Factory, State.

### Project 3 – Food Delivery System

- Order management
- Restaurant assignment
- Delivery charge calculation
- Delivery status tracking
- Notifications

Concepts: Strategy, State, Observer, concurrency and extensibility.

## Current Practical Module – Strategy Pattern

Business scenario: Food delivery charge calculation.

Supported delivery types:

- Normal Delivery – fixed charge.
- Express Delivery – distance-based charge.
- Premium Delivery – no delivery charge.
- Scheduled Delivery – new requirement to be added as an extension.

### Implementation 1 – Core Java

- Define the strategy interface.
- Implement individual delivery strategies.
- Create a strategy factory.
- Create a service that executes the selected strategy.
- Select and execute strategies at runtime.
- Write unit tests.
- Add a new strategy without modifying existing implementations.

### Implementation 2 – Spring Boot

- Register strategies as Spring beans.
- Understand `@Component` and bean naming.
- Inject all strategy implementations using `Map<String, DeliveryChargeStrategy>`.
- Implement a Spring-managed strategy factory.
- Understand constructor injection and bean lifecycle.
- Expose the functionality through a REST endpoint.
- Test the application and individual components.

### Comparison

Understand the differences between:

- Manual object creation vs Spring-managed beans.
- Factory selection vs Dependency Injection.
- Java `Map` lookup vs Spring's injected bean map.
- Unit testing with manually constructed objects vs Spring test support.
- Where Spring helps and where the underlying design remains unchanged.

## Interview Questions

- What problem does the Strategy pattern solve?
- When would you choose Strategy over inheritance?
- What is the difference between Strategy and Factory?
- Does using an interface automatically mean you have implemented Strategy?
- How can a new strategy be introduced without modifying existing code?
- How does Spring inject multiple implementations of the same interface?
- What is the role of a factory when Spring already manages object creation?
- What are the trade-offs of using a strategy map?
- How would you test a strategy independently?
- How would you handle an unsupported strategy type?

## Revision Notes

Maintain concise notes for:

- Pattern intent
- Problem addressed
- Class responsibilities
- UML/class diagram
- Core Java implementation
- Spring Boot implementation
- Real-world use cases
- Advantages and disadvantages
- Common mistakes
- Interview questions

## Completion Criteria

A pattern is complete only when I can:

- Explain the problem it solves without memorized definitions.
- Identify a suitable real-world use case.
- Explain when not to use it.
- Implement it independently in Core Java.
- Explain and implement its Spring Boot integration where relevant.
- Extend the implementation when requirements change.
- Write meaningful unit tests.
- Discuss trade-offs and defend the design in an LLD interview.

## Progress

- Overall status: In Progress
- Design fundamentals: SRP introduced; further practice pending.
- Strategy Pattern: Concept introduced; implementation and hands-on exercises pending.
- Core Java implementation: Pending.
- Spring Boot implementation: Pending.
- Remaining patterns: Not Started.
