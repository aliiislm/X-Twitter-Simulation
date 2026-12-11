<div align="center">

# 𝕏 Simulation

**A desktop social media app inspired by X (Twitter), built with Java and JavaFX.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-4285F4?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![MVC](https://img.shields.io/badge/Architecture-MVC-111111?style=for-the-badge)

Individual project for the Advanced Programming course

</div>

---

## 📖 About

X Simulation recreates the core of a social networking platform: users publish content, interact with each other, exchange direct messages and manage their profiles, all through a client-server desktop application.

---

## ✨ Features

### 👤 User Management
- Registration and login
- Personal profiles
- Follow and unfollow users

### 📝 Posts and Interactions
- Create, edit and delete posts
- Like and unlike
- Comment and reply
- Repost (retweet)
- Image and video attachments

### 🌐 Social
- Home timeline and posts feed
- Search for users and posts
- Notifications
- Direct messaging

---

## 🛠️ Technologies

| Technology | Purpose |
|---|---|
| **Java** | Core application development |
| **JavaFX** | Graphical user interface |
| **FXML** | UI layout and components |
| **MySQL** | Persistent data storage |
| **Java Collections** | Data management |
| **Java Sockets** | Client-server communication |
| **Multithreading** | Concurrent operations |

---

## 🏗️ Architecture

The app follows **MVC** to keep responsibilities separate.

| Layer | Responsibility |
|---|---|
| **Model** | Application data and access to the data layer |
| **View** | JavaFX and FXML interface |
| **Controller** | Handles user actions and connects the view with the model |

### 🔌 Client-Server

Client and server communicate over sockets. Multithreading handles concurrent operations without blocking the interface.

### 🗄️ Database

MySQL stores user accounts, posts, interactions and messages. Media attachments are stored as file paths in the database.

---

## 🚀 Getting Started

### Prerequisites

- JDK
- JavaFX SDK
- MySQL Server
- IntelliJ IDEA

### Setup

1. Clone the repository

   ```bash
   git clone https://github.com/aliiislm/X-Simulation.git
   ```

2. Open the project in IntelliJ IDEA and configure the JavaFX SDK.
3. Create the MySQL database and set your connection settings.
4. Start the server.
5. Run the application from its main class.

> Database credentials and server settings may need to be adjusted for your local environment.

---

## 🎯 Project Goal

Practical experience with JavaFX, MVC, socket programming, multithreading and relational databases, applied to a real social networking platform.

---

## 👤 Author

**Ali Salimi**
GitHub: [@aliiislm](https://github.com/aliiislm)

---

<div align="center">

*An educational project inspired by X (formerly Twitter). Not affiliated with or endorsed by X Corp.*

</div>
