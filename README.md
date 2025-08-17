# Personal Blog 📝✨

Build a modern personal blog to write and publish articles on various topics.  
This project is implemented using **Spring MVC** 🚀, **Thymeleaf** 🧩 templates, **basic CSS** 🎨 for styling, and **basic HTTP authentication** 🔐 via Spring Security.

## Features 🌟

- **Guest Section:** 👥
    - View all published articles 📚
    - Read article details 📰
    - Simple, clean UI for browsing posts 🖥️

- **Admin Section:** 🔧
    - Log in with basic HTTP auth (Spring Security) 🔒
    - Create new articles via an HTML form ✍️
    - Edit existing articles 🛠️
    - Delete articles 🗑️
    - All article management is secured and accessible only to admins 👤

- **File-based Article Storage:** 📁
    - Each article is stored as a separate JSON file in a directory on the server, using the filesystem 💾

- **Frontend:** 🌐
    - Uses Thymeleaf template engine for dynamic HTML rendering 🧩
    - Responsive basic styling with CSS (no JS required) 🎨

## Tech Stack 🛠️

- **Backend:** Spring MVC
- **Templating:** Thymeleaf
- **Styling:** CSS
- **Authentication:** Spring Security (HTTP Basic)

## Getting Started 🚀

### Prerequisites ✅

- Java 17+ ☕
- Maven or Gradle ⚙️

### How to Run 🏃

1. **Clone the repository:**
    ```bash
    git clone https://github.com/yourusername/personal-blog.git
    cd personal-blog
    ```
2. **Update credentials:**  
   Set your admin username and password in the `application.properties` or the Spring Security configuration file. 🔐

3. **Build and run the application:**
    ```bash
    ./mvnw spring-boot:run
    ```

4. **Access the Blog:**
    - Guest section: `http://localhost:8080/` 🌍
    - Admin section: `http://localhost:8080/admin` (Login required) 🔑


This project was inspired by the [Personal Blog Project Idea](https://roadmap.sh/projects/personal-blog) from [roadmap.sh](https://roadmap.sh). 🌟

