Spring EntityManager Dictionary Application
--------------------------------------------

A Spring Boot application demonstrating EntityManager usage for managing a multilingual dictionary. This project showcases how to work with JPA's EntityManager directly instead of using Spring Data JPA repositories, giving you fine-grained control over database operations.

What This Project Demonstrates
-------------------------------

This application serves as a practical example of Spring Framework concepts:

- EntityManager API: Direct usage of JPA's EntityManager for CRUD operations
- Spring Dependency Injection: Constructor-based injection and component scanning
- Transaction Management: Using @Transactional annotations for database operations
- JPQL Queries: Writing custom queries with Java Persistence Query Language
- Entity Lifecycle: Managing entity persistence, merging, and removal
- H2 Database: In-memory/file-based database for development
- Spring Profiles: Configuring different display formatters based on active profile

Features
--------

The application provides a command-line interface for managing a trilingual dictionary (Polish, English, German):

- Add entries: Store new word translations
- Display all words: View the entire dictionary
- Search: Find words by language and substring
- Sort: Order entries by any language field (ascending/descending)
- Update: Modify existing dictionary entries
- Delete: Remove entries by ID
- Quiz mode: Test your knowledge with random translation questions

Project Structure
-----------------

```
src/main/java/myproject/s29315tpo03entitymanager/
├── FlashcardsApp.java              # Main Spring Boot application
├── controller/
│   └── FlashcardsController.java   # CLI controller handling user input
├── model/
│   └── Entry.java                  # JPA entity representing dictionary entries
├── repository/
│   └── EntryRepository.java        # Repository using EntityManager directly
└── service/
    ├── EntryService.java           # Business logic layer
    ├── QuizService.java            # Quiz functionality
    ├── InitialDatabaseService.java # Database initialization
    └── display/
        ├── DisplayService.java     # Display formatting service
        ├── WordFormatter.java      # Interface for formatters
        ├── OriginalFormatter.java  # No formatting
        ├── CapitalFormatter.java   # Uppercase formatting
        ├── LowerFormatter.java     # Lowercase formatting
        └── WordFormatter.java      # Capitalize first letter
```

Key Spring Concepts Demonstrated
---------------------------------

EntityManager Usage

The EntryRepository class shows how to use EntityManager for various operations:

- Persist: em.persist(entry) - Add new entities
- Find: em.find(Entry.class, id) - Retrieve by ID
- Merge: em.merge(entry) - Update existing entities
- Remove: em.remove(entry) - Delete entities
- JPQL Queries: em.createQuery(jpql, Entry.class) - Custom queries

Transaction Management

Methods are annotated with @Transactional to ensure data consistency:

```java
@Transactional
public void addEntry(String pol, String eng, String ger) {
    Entry entry = new Entry(pol, eng, ger);
    entryRepository.add(entry);
}
```

Dependency Injection

The project uses constructor-based injection throughout:

```java
@Autowired
public FlashcardsController(EntryService entryService, 
                           DisplayService displayService, 
                           QuizService quizService) {
    this.entryService = entryService;
    // ...
}
```

Prerequisites
-------------

- Java 24 (or compatible version)
- Gradle 7.x or higher

Running the Application
-----------------------

1. Clone the repository:
```bash
git clone https://github.com/beraerr/spring-entitymanager-dictionary.git
cd spring-entitymanager-dictionary
```

2. Build the project:
```bash
./gradlew build
```

3. Run the application:
```bash
./gradlew bootRun
```

The application will:
- Initialize the H2 database
- Create the entry table if it doesn't exist
- Populate initial dictionary entries (if database is empty)
- Start the interactive CLI menu

Configuration
-------------

Database configuration is in src/main/resources/application.yml:

```yaml
spring:
  datasource:
    url: jdbc:h2:file:./db/flashcards
    username: bera
    password: test
  jpa:
    show-sql: true
    hibernate:
      ddl-auto: update
```

The H2 console is available at: http://localhost:8080/my-h2-console

Usage Example
-------------

Once the application starts, you'll see a menu:

```
=== OPTIONS ===
1) Add word
2) Display words
3) Run test
4) Search
5) Sort words
6) Update word
7) Delete word
8) Exit
What's your choice:
```

Adding a Word
Select option 1 and enter translations in Polish, English, and German.

Running a Quiz
Select option 3. The app will show a random word in one language and ask you to translate it to the other two languages.

Searching
Select option 4, choose a language (polish/english/german), and enter a substring to search for.

Database Schema
---------------

The Entry entity maps to the entry table:

- id (INT, Primary Key, Auto-generated)
- polish_word (VARCHAR)
- english_word (VARCHAR)
- german_word (VARCHAR)

Why EntityManager Instead of Spring Data JPA?
----------------------------------------------

While Spring Data JPA provides convenient repository interfaces, using EntityManager directly offers:

1. Full Control: Direct access to JPA's lower-level API
2. Custom Queries: More flexibility in writing complex JPQL queries
3. Learning: Better understanding of how JPA works under the hood
4. Fine-tuning: Ability to optimize queries and manage entity lifecycle precisely

Technologies Used
-----------------

- Spring Boot 3.4.4: Application framework
- Spring Data JPA: JPA support (EntityManager)
- H2 Database: Embedded database
- Jakarta Persistence: JPA API (formerly javax.persistence)
- Gradle: Build tool

License
-------

This project is for educational purposes, demonstrating Spring Framework and EntityManager usage.
