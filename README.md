# X (Twitter) Simulation

A desktop social media application inspired by X (formerly Twitter), developed using Java and JavaFX as an individual project for the Advanced Programming course.

The application recreates the core functionality of a social networking platform, allowing users to publish content, interact with other users, communicate through direct messages, and manage their profiles.

## Features

### User Management
- User registration and login.
- Personal user profiles.
- Following and unfollowing other users.

### Posts and Interactions
- Create, edit, and delete posts.
- Like and unlike posts.
- Comment and reply to posts.
- Repost (retweet) functionality.
- Image and video attachments.

### Social Features
- Home timeline and posts feed.
- Search for users and posts.
- Notifications.
- Direct messaging between users.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| JavaFX | Graphical user interface |
| FXML | UI layout and component structure |
| MySQL | Persistent data storage |
| Java Collections | Data management |
| Java Sockets | Client-server communication |
| Multithreading | Concurrent application operations |

## Architecture

The application follows the **Model-View-Controller (MVC)** architectural pattern to separate application responsibilities and improve code organization.

- **Model:** Handles application data and interactions with the underlying data layer.
- **View:** Defines the graphical interface using JavaFX and FXML.
- **Controller:** Manages user interactions and coordinates communication between the view and model.

## Client-Server Communication

The application implements socket-based communication between the client and server.

Multithreading is used to support concurrent operations and handle communication without blocking the application's main interface.

## Database

MySQL is used for persistent data storage.

The database manages application information, including user accounts, posts, interactions, and messaging data. Media attachments are handled using file paths stored in the database.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- JavaFX SDK
- MySQL Server
- IntelliJ IDEA

### Installation and Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/aliiislm/X-Simulation.git
   ```

2. Open the project in IntelliJ IDEA.

3. Configure the JavaFX SDK and project dependencies.

4. Set up your MySQL server and create the required database.

5. Configure the database connection settings according to your local MySQL configuration.

6. Ensure the server component is configured and running.

7. Run the application from its main class.

*Note: Database credentials, connection settings, and server configuration may need to be adjusted for your local environment.*

## Project Background

This project was developed individually as part of the Advanced Programming course.

The main objective was to gain practical experience in Java desktop application development while implementing a social networking platform with client-server communication, database integration, and concurrent operations.

It provided hands-on experience with JavaFX, MVC architecture, socket programming, multithreading, and relational database management.

## Author

**Ali Salimi**

- GitHub: [@aliiislm](https://github.com/aliiislm)

---

*This project is an educational simulation inspired by X (formerly Twitter). It is not affiliated with or endorsed by X Corp.*
