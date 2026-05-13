# Study Tracker 📚

A desktop productivity application built with Java and JavaFX that helps students manage assignments, track deadlines, and visualize academic progress — all in one place.

## Screenshots

### Database Setup
<img width="736" height="260" alt="database-name" src="https://github.com/user-attachments/assets/7b4ab0fe-ce55-46f8-9dec-2fcb29c5a845" />
<img width="784" height="262" alt="database-username" src="https://github.com/user-attachments/assets/58106b9c-9af7-47b8-9006-5ad5fe5f9630" />
<img width="776" height="260" alt="database-password" src="https://github.com/user-attachments/assets/4b202a34-41f5-4d73-baa9-cf41371df827" />


On first launch, Study Tracker detects if a database config file exists. If not, it walks the user through a step-by-step setup — entering the database name, username, and password. The credentials are saved locally so the setup only runs once.

### Login
<img width="1389" height="868" alt="login" src="https://github.com/user-attachments/assets/56caac90-98d4-4439-a293-5222c7bc07b9" />
Secure login screen with username and password authentication. New users can register via the sign-up link.

### Sign Up
<img width="1389" height="868" alt="signup" src="https://github.com/user-attachments/assets/6d387946-7e32-4ff3-980f-6aa75b69c6ae" />
Account registration with username, email, password, and confirmation fields backed by a real database.

### Home Dashboard
<img width="780" height="584" alt="home" src="https://github.com/user-attachments/assets/9501475e-dfb4-4293-a1bc-0cb501b7169b" />
The dashboard gives students an instant overview of their academic workload — categorized into Past Due, Upcoming, Today, and Ungraded tasks.

### Graphs & Analytics
<img width="780" height="584" alt="graphs" src="https://github.com/user-attachments/assets/dd5c7adf-1fd9-441b-9ad7-9ff4af1cfcd7" />
Visual analytics page showing task status, priority breakdown, tasks per course, and tasks per category through interactive pie and bar charts.

### Tasks
<img width="792" height="584" alt="tasks" src="https://github.com/user-attachments/assets/c856d53b-0819-4e53-b547-4488ed5f77bf" />
The tasks page lets users add, manage, and organize assignments across courses and categories.

### Account Settings
<img width="918" height="576" alt="settings" src="https://github.com/user-attachments/assets/b8c27b53-416c-4534-a5a9-49ddb49daddf" />
Full account management including username, email, and password updates, alongside app preferences, themes, and sound settings.

---

## Features

- **First-run Database Setup** — automatically detects missing config and guides users through database configuration on first launch
- **User Authentication** — secure sign-up and login with persistent user accounts
- **Task Management** — add, edit, and delete assignments organized by course and category
- **Smart Dashboard** — automatically categorizes tasks into Past Due, Today, Upcoming, and Ungraded
- **Data Visualization** — pie and bar charts showing task status, priority levels, and workload distribution
- **Calendar View** — see upcoming deadlines at a glance
- **Account Settings** — update username, email, and password; customize themes and preferences
- **Database Integration** — real SQL database backend using the DAO pattern for clean data access
- **Multi-user Support** — each user has their own isolated data and profile

## Tech Stack

- **Language:** Java
- **UI Framework:** JavaFX
- **Database:** SQL (user-configured)
- **Architecture:** DAO pattern, POJO models, Scene-based navigation
- **Build Tool:** Gradle

## Project Structure

```
src/main/java/org/example/studytracker/
├── DAOs/          # Data Access Objects — database queries and CRUD operations
├── Database/      # Database connection and initialization logic
├── Helpers/       # Utility and helper classes
├── Panes/         # Reusable UI pane components
├── POJO/          # Plain Java objects (data models)
├── Scenes/        # Application screens and scene controllers
└── Tables/        # Table view components for task display
```

## Getting Started

### Prerequisites

- Java 22+
- JavaFX 23
- A local SQL database (MySQL recommended)

### Run the project

```bash
git clone https://github.com/AK-Rayyan/Study-Tracker.git
cd Study-Tracker
./gradlew run
```

On first launch, the app will prompt you to enter your database name, username, and password. These are saved locally — you won't be asked again on future runs.

## Version History

- **0.1** — Initial release

## License

This project is licensed under the MIT License.
