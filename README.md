# Concert City App

## Project Overview

Concert City App is a Kotlin console-based application developed as part of the Software Development Tools module at SETU.

The application allows users to manage concert tours, venues and the many-to-many relationships between them. Users can record ticket sales, calculate estimated financial performance and analyse venue attendance.

## Features

### Tour Management
- Add, list, update and delete tours.
- Search tours by name and artist.
- Filter tours by genre, year and touring status.

### Venue Management
- Add, list, update and delete venues.
- Search venues by name.
- Filter venues by city and country.

### Tour Stop Management
- Assign multiple venues to a tour.
- Assign multiple tours to a venue.
- Record and update ticket sales and ticket prices.
- View venues associated with a tour.
- View tours associated with a venue.
- Remove tour stops.
- Automatically remove associated tour stops when deleting a tour or venue through the console.

### Financial and Attendance Reports
- Ticket revenue.
- Venue setup costs.
- Estimated profit or loss.
- Venue occupancy percentages.
- Overall tour financial performance.

Estimated profit is calculated using ticket revenue minus venue setup costs. Other touring expenses are not included.

### Data Persistence
- Save and load application data using XML.
- Preserve relationships between tours and venues.
- Maintain unique identifiers when loading saved data.

### Input Validation
- Validate numeric and text inputs.
- Prevent duplicate tour stop assignments.
- Prevent ticket sales exceeding venue capacity.
- Prevent negative ticket prices and setup costs.
- Provide feedback for invalid operations.

## Application Architecture

The application follows a Service Layer architecture with separation of concerns.

| Component | Responsibility |
|---|---|
| Model | Represents tours, venues and tour stops |
| Service | Handles business logic, CRUD operations, validation and reporting |
| Persistence | Handles XML serialization and deserialization |
| Utils | Provides reusable console input functions |
| Main | Handles menus and user interaction |

## Data Relationships

The application implements a many-to-many relationship between Tour and Venue through the TourStop model.

A tour can visit multiple venues, and a venue can host multiple tours. Each TourStop stores the associated tour ID, venue ID, ticket sales and ticket price.

## Technologies Used

- Kotlin
- JDK 25
- IntelliJ IDEA
- Gradle
- Git and GitHub
- JUnit 5
- JaCoCo
- Ktlint
- Dokka
- Jackson XML
- GitHub Actions

## Running the Application

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Ensure JDK 25 is configured.
4. Synchronise the Gradle project.
5. Run the main function in Main.kt.

## Automated Testing

JUnit 5 tests cover the Service Layer, including CRUD operations,
many-to-many relationships, financial calculations, searching,
filtering, input validation and XML persistence.

JaCoCo is used to measure automated test coverage.

### JUnit Test Results

| Test Class | Tests | Passed |
|---|---:|---:|
| TourServiceTest | 33 | 33 |
| VenueServiceTest | 29 | 29 |
| TourStopServiceTest | 24 | 24 |
| ReportServiceTest | 18 | 18 |
| PersistenceTest | 8 | 8 |
| **Total** | **112** | **112** |

- Success rate: 100%
- Failed tests: 0
- Skipped tests: 0

### Code Coverage Results

| Package | Instruction Coverage | Branch Coverage |
|---|---:|---:|
| Service | 98% | 88% |
| Persistence | 100% | N/A |
| Model | 45% | N/A |
| Main | 0% | 0% |
| Utils | 0% | 0% |
| Overall | 43% | 44% |

Automated testing primarily focuses on the Service Layer, where
the application's business logic resides.

The lower overall coverage is due to the console interface and
user input utilities not being covered by automated tests.

### Test and Coverage Reports

Generated reports can be accessed at:

- JUnit: `build/reports/tests/test/index.html`
- JaCoCo: `build/reports/jacoco/test/html/index.html`

Reports are also available as downloadable artifacts through
the GitHub Actions workflow.

## Gradle Tasks

| Task | Description |
|---|---|
| build | Builds and verifies the application |
| test | Executes automated JUnit tests |
| jacocoTestReport | Generates code coverage reports |
| ktlintCheck | Checks Kotlin code formatting |
| ktlintFormat | Automatically formats Kotlin code |
| dokkaGenerate | Generates project documentation |
| distZip | Packages the application |
| generateProjectReports | Executes testing, coverage, formatting checks and documentation generation |

## Continuous Integration

GitHub Actions automatically builds and verifies the application when changes are pushed or pull requests are created against the master branch.

Generated project reports are uploaded as downloadable workflow artifacts.

## Development Process

The application was developed incrementally across ten sprints using GitHub issues, feature branches, commits, pull requests and versioned releases.

## Author

Jeff McCabe

Software Development Tools — SETU