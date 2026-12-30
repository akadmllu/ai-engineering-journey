# 09 Low-Level Design (LLD)

## Learning Objectives

Build the ability to design maintainable, extensible and testable object-oriented systems for practical backend engineering and Senior Software Engineer interviews.

- Translate business requirements into classes, objects, responsibilities and interactions.
- Apply OOP, SOLID and design principles without over-engineering.
- Understand the intent, structure and trade-offs of commonly used design patterns.
- Recognize when a pattern is useful and when a simpler design is better.
- Create and explain UML class diagrams and sequence diagrams.
- Implement designs using Core Java and, where relevant, Spring Boot.
- Design for testability, extensibility, immutability and thread safety.
- Explain and defend design decisions in LLD interviews.

## Prerequisites

- Basic Java syntax, classes, interfaces, inheritance and exceptions.
- Basic understanding of collections and generics.
- Familiarity with Maven and JUnit is useful for hands-on exercises.
- Basic Git and GitHub knowledge for maintaining practical projects.
- Spring Boot knowledge is useful for the Spring implementation stage; Core Java comes first.

## Topics

### 1. Object-Oriented Design Fundamentals

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Classes and Objects | State, behaviour, identity, object collaboration | Needs Revision |
| 2 | Encapsulation | Access control, invariants, protecting object state | Needs Revision |
| 3 | Abstraction | Interfaces, abstract classes, contracts | Needs Revision |
| 4 | Inheritance | Method overriding, inheritance trade-offs | Needs Revision |
| 5 | Polymorphism | Compile-time and runtime polymorphism, dynamic dispatch | Needs Revision |
| 6 | Composition vs Inheritance | Delegation, reuse, flexibility | Needs Revision |
| 7 | Object Relationships | Association, aggregation and composition | Needs Revision |
| 8 | Coupling and Cohesion | Dependency direction, responsibility boundaries | Needs Revision |
| 9 | UML Class Diagrams | Classes, interfaces, relationships, multiplicity, visibility | Pending |
| 10 | UML Sequence Diagrams | Lifelines, messages, object interactions, call flow | Pending |
| 11 | Object Lifecycle | Construction, ownership, immutability, resource lifecycle | Pending |

### 2. SOLID and Design Principles

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Single Responsibility Principle (SRP) | Cohesive responsibilities, reasons to change | Needs Revision |
| 2 | Open/Closed Principle (OCP) | Extension without repeated modification, variation points | Needs Revision |
| 3 | Liskov Substitution Principle (LSP) | Contracts, substitutability, inheritance correctness | Needs Revision |
| 4 | Interface Segregation Principle (ISP) | Focused interfaces, client-specific contracts | Needs Revision |
| 5 | Dependency Inversion Principle (DIP) | Abstractions, dependency direction, decoupling | Needs Revision |
| 6 | DRY | Avoiding duplicated knowledge and logic | Pending |
| 7 | KISS | Choosing the simplest adequate design | Pending |
| 8 | YAGNI | Avoiding speculative functionality | Pending |
| 9 | Composition over Inheritance | Reuse through composition and delegation | Pending |
| 10 | Program to an Interface | Depend on contracts rather than concrete implementations | Pending |

### 3. Creational Design Patterns

| # | Pattern | Subtopics | Status |
|---:|---|---|---|
| 1 | Singleton | Controlled single instance, thread-safety, alternatives | Pending |
| 2 | Factory Method | Encapsulating object creation, creator and product abstractions | Pending |
| 3 | Abstract Factory | Creating families of related objects | Pending |
| 4 | Builder | Step-by-step construction, validation, immutable objects | Pending |
| 5 | Prototype | Creating objects by copying an existing prototype | Pending |

### 4. Structural Design Patterns

| # | Pattern | Subtopics | Status |
|---:|---|---|---|
| 1 | Adapter | Integrating incompatible interfaces and third-party services | Pending |
| 2 | Decorator | Adding responsibilities dynamically without modifying the original class | Pending |
| 3 | Facade | Providing a simple interface over a complex subsystem | Pending |
| 4 | Proxy | Controlling access, lazy loading, remote access, protection | Pending |
| 5 | Composite | Treating individual objects and groups uniformly | Pending |
| 6 | Bridge | Separating abstraction from independently varying implementations | Pending |
| 7 | Flyweight | Sharing common state to reduce memory usage | Pending |

### 5. Behavioral Design Patterns

| # | Pattern | Subtopics | Status |
|---:|---|---|---|
| 1 | Strategy | Interchangeable algorithms, runtime behaviour selection | In Progress |
| 2 | Observer | Publisher/subscriber relationships, event notification | Pending |
| 3 | State | Behaviour changes based on an object's current state | Pending |
| 4 | Template Method | Algorithm skeleton with customizable steps | Pending |
| 5 | Command | Encapsulating requests as objects, queueable operations | Pending |
| 6 | Chain of Responsibility | Passing requests through a sequence of handlers | Pending |
| 7 | Iterator | Traversing collections without exposing internal representation | Pending |
| 8 | Mediator | Centralizing communication between collaborating objects | Pending |
| 9 | Memento | Capturing and restoring object state | Pending |
| 10 | Visitor | Adding operations over a stable object structure | Pending |
| 11 | Interpreter | Representing and evaluating a simple language or grammar | Pending |

### 6. Advanced LLD and Backend Design Concepts

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Dependency Injection | Constructor injection, dependency boundaries, composition root | Pending |
| 2 | Immutability | Immutable objects, defensive copies, value objects | Pending |
| 3 | Thread-Safe Object Design | Shared mutable state, synchronization, safe publication | Pending |
| 4 | DDD Fundamentals | Entity, Value Object, Aggregate, Repository, bounded context basics | Pending |
| 5 | Repository and Service Patterns | Persistence abstraction, business orchestration, responsibility boundaries | Pending |
| 6 | Validation and Business Rules | Invariants, validation ownership, domain rules | Pending |
| 7 | Exception Design | Domain and technical exceptions, error translation | Pending |
| 8 | Extensibility and Testability | Dependency seams, unit testing, avoiding unnecessary abstractions | Pending |
| 9 | Resource and Object Lifecycle | Resource ownership, cleanup, lifecycle management | Pending |
| 10 | Concurrency-Aware Design | Race conditions, idempotency, coordination at object/service level | Pending |

### 7. Practical Projects

We will use projects to integrate patterns and principles. Similar projects or exercises will be consolidated so that we do not repeat the same work under different names.

| # | Project | Scope and concepts | Status |
|---:|---|---|---|
| 1 | Delivery Charge Calculator | Strategy, Factory, validation, composition and unit testing; existing implementation | In Progress |
| 2 | Food Delivery and Order Management System | Orders, checkout, delivery, payment integration, notifications and lifecycle; main evolving portfolio project | Planned |
| 3 | Parking Lot | Object modelling, composition, Strategy, State and extensibility | Planned |
| 4 | Tic Tac Toe | Board modelling, player turns, game state, validation and win/draw detection | Planned |
| 5 | Logging System | Log levels, appenders, formatting, configuration and extensible output destinations | Planned |
| 6 | Snake and Ladder | Board, players, dice, turns, snakes/ladders and game flow | Planned |
| 7 | Vending Machine | Inventory, payments, state transitions, item dispensing and change handling | Planned |
| 8 | ATM | Account operations, authentication boundary, cash dispensing and transaction workflow | Planned |
| 9 | Chess Game | Board and piece modelling, legal moves, turns, check/checkmate and game state | Planned |
| 10 | Cricbuzz / CricInfo | Match, teams, players, innings, score updates and live event modelling | Planned |
| 11 | Inventory Management System | Products, stock, reservations, replenishment and inventory adjustments | Planned |
| 12 | Undo / Redo Feature | Command, Memento, history management and state restoration | Planned |
| 13 | Online Auction | Auction lifecycle, bids, bidder rules, notifications and concurrency considerations | Planned |
| 14 | Elevator System | State, Strategy, scheduling rules and object collaboration | Planned |
| 15 | Library Management System | Domain modelling, object relationships and responsibility boundaries | Planned |
| 16 | Movie Ticket Booking | Reservation lifecycle, seat availability and concurrency | Planned |
| 17 | Splitwise | Domain modelling, expense-splitting strategies and balance calculation | Planned |
| 18 | Ride Booking | Booking lifecycle, matching strategies and state transitions | Planned |

Payment Integration and Notification will normally be developed as modules or focused exercises within the Food Delivery and Order Management project rather than duplicate standalone projects. We can still use them as independent mini-exercises when a pattern needs focused practice.

### 8. LLD Interview Preparation

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Requirement Analysis | Functional requirements, assumptions, constraints, clarifying questions | Pending |
| 2 | Use Case Identification | Actors, use cases, main and alternate flows | Pending |
| 3 | Class and Responsibility Design | Entities, value objects, services, interfaces | Pending |
| 4 | UML Communication | Class diagrams and sequence diagrams | Pending |
| 5 | Pattern Selection | Identifying design pressure, choosing patterns and alternatives | Pending |
| 6 | Extensibility Discussion | New requirements, change impact, OCP and coupling | Pending |
| 7 | Edge Cases and Failure Handling | Validation, exceptions, lifecycle and concurrency concerns | Pending |
| 8 | Design Review | Trade-offs, over-engineering, simplification and critique | Pending |
| 9 | Timed LLD Exercises | Designing and explaining a solution within interview constraints | Pending |
| 10 | Mock Interviews | Follow-up questions, implementation discussion and design defence | Pending |

## Learning Approach

We will follow a **learn → implement → apply → review** approach. We will not study all patterns in isolation before starting projects.

### Daily Learning Target

| Activity | Target |
|---|---|
| Learn new patterns | Aim for 2–3 related patterns per learning day |
| Understand internals | Identify participants, responsibilities, collaborations and execution flow |
| Core Java implementation | Implement the patterns ourselves, not just read sample code |
| Real-world use cases | Identify where each pattern is useful in backend/business systems |
| Project application | Apply patterns to a project or a focused mini-exercise |
| Review | Discuss trade-offs, alternatives, pitfalls and interview questions |

**Important:** Two to three patterns is a target, not a deadline. If a pattern is complex or understanding is incomplete, we will slow down. A pattern is not marked complete until understanding is demonstrated.

### Learning Cycle

| Step | Activity | Expected result |
|---:|---|---|
| 1 | Understand the design problem | Explain what problem exists before selecting a pattern |
| 2 | Learn 2–3 related patterns | Understand intent, structure and object interactions |
| 3 | Implement in Core Java | Working implementation with meaningful tests |
| 4 | Study real-world usage | Connect the pattern to a practical backend scenario |
| 5 | Apply to a project | Add the pattern only when the requirement justifies it |
| 6 | Review and assess | Explain trade-offs, alternatives and design decisions |
| 7 | Document the session | Update the Word master notes and this README's progress |

### Project Strategy

- Start with the existing Delivery Charge Calculator and complete the current Strategy work.
- After a small group of patterns, build or extend a practical project.
- Use the Food Delivery and Order Management System as the main evolving project.
- Use focused projects such as Parking Lot, Elevator and Splitwise to practise domain-specific modelling.
- Payment and Notification are treated as modules or focused exercises where appropriate, not duplicate full projects.
- Do not force every design pattern into every project.

## Practical Exercises

### Main Project – Food Delivery and Order Management System

| Stage | Scope | Patterns and concepts to consider | Status |
|---:|---|---|---|
| 1 | Delivery charge calculation | Strategy, Factory, validation | In Progress / existing work |
| 2 | Order construction and checkout | Builder, Factory, SOLID | Planned |
| 3 | Order status notifications | Observer | Planned |
| 4 | External payment integration | Adapter, Strategy | Planned |
| 5 | Discounts and optional add-ons | Decorator, where justified | Planned |
| 6 | Order lifecycle | State | Planned |
| 7 | Validation workflow | Chain of Responsibility, where justified | Planned |
| 8 | Spring Boot implementation | Dependency Injection, REST APIs, application structure | Planned |
| 9 | Persistence and testing | Repository responsibilities, unit and integration tests | Planned |

## Interview Questions

Interview preparation is integrated into every topic:

- Explain the concept or pattern in your own words.
- Identify the design problem before proposing a solution.
- Explain the participating classes and their responsibilities.
- Trace the flow of calls between objects.
- Compare alternatives and explain trade-offs.
- Identify situations where the pattern should not be used.
- Refactor a tightly coupled or poorly designed example.
- Extend an existing design when a new requirement is introduced.
- Implement the design in Java and explain important decisions.
- Answer follow-up questions as in a senior engineering interview.

## Revision Notes

Maintain one consolidated Word document:

- `LLD_Complete_Notes.docx`

After each learning session, update the same document with:

- Concepts and pattern intent.
- Class responsibilities and object interactions.
- Diagrams or textual sequence flows where useful.
- Core Java implementation examples and important code decisions.
- Real-world use cases and project application.
- Trade-offs, alternatives and common mistakes.
- Questions asked, learner answers, corrections and revision points.
- Session progress and the next checkpoint.

The Word document is the detailed learning reference. This README is the roadmap and progress tracker. This avoids having to search through old chat messages to recover explanations.

## Completion Criteria

A topic is marked **Completed** only when:

1. The concept has been taught.
2. The learner can explain the problem it solves in their own words.
3. The learner can explain the design and object interactions.
4. The learner can implement the concept where applicable.
5. The learner can identify trade-offs and when not to use it.
6. Interview-level questions have been evaluated.
7. The concept has been applied in a practical exercise where relevant.

Status definitions:

- **Not Started** — not yet taught.
- **Pending** — planned but not yet started.
- **In Progress** — currently being learned or practised.
- **Needs Revision** — previously taught but understanding needs reinforcement.
- **Completed** — understanding has been demonstrated and completion criteria met.

## Progress

- Overall Status: In Progress
- OOP Fundamentals: Previously covered; reassessment and revision required.
- SOLID Principles: Previously covered; reassessment and practical reinforcement required.
- Creational Patterns: Not Started.
- Structural Patterns: Not Started.
- Behavioral Patterns: Strategy in progress; other patterns pending.
- Advanced LLD Concepts: Not Started.
- UML: To be reinforced through practical design exercises.
- Practical Projects: Delivery Charge Calculator / Strategy mini-project in progress.
- LLD Interview Preparation: Not Started.
- Documentation: `LLD_Complete_Notes.docx` created as the ongoing detailed learning reference.

### Immediate Next Steps

1. Resume the existing Core Java Strategy implementation; do not restart it.
2. Finish essential Strategy design decisions and review the existing tests without over-expanding the test suite.
3. Learn the next related patterns, aiming for 2–3 per learning day when the concepts allow.
4. For each pattern, implement it in Core Java and connect it to a real use case.
5. After the first small group, build an integrated order/checkout workflow.
6. Record each session's explanations, examples, decisions and assessment in `LLD_Complete_Notes.docx`.

**Guiding principle:** Learn a small group of concepts, implement them, apply them to a realistic use case, document the learning and review the design. The goal is sound engineering judgement—not the maximum number of patterns in a codebase.
