# 📚 Libronova

---

## ✨ What does this project do?

Libronova is a complete management system that helps you:

- 👥 Manage users and their roles.
- 📖 Handle book catalog with stock control.
- 🧑‍🤝‍🧑 Manage members and their activities.
- 📅 Track loans and returns of books.
- 🔍 Keep an audit trail of all important actions.
- 📝 Log events and activities in a centralized log file (`app.log`).

---

## 🏗️ Architecture

- 🗃️ **DAO Layer:** Direct communication with the database.
- ⚙️ **Service Layer:** Business logic and coordination.
- 🧰 **Centralized Logger:** Uses `AppLogger` to keep logs in `app.log` and console.
- ✅ **Automated Tests:** Unit tests for DAOs and services grouped in a test suite.

---

## 🚀 How to run the project

### Prerequisites

- ☕ Java JDK 21+
- ⚙️ Maven (optional, if you want to build/run with it)
- 🛢️ MySQL or compatible database set up with required schema
- 🔧 Database connection configured in `ConnectionFactory`

---

### Build using Maven

mvn clean install


### 🧪 Run all tests

- Libronova includes a complete test suite located under:

- src/test/java/com/library/libronova/TestSuite.java


- You can execute all tests by running:

- mvn test


- or directly from your IDE by right-clicking on `TestSuite.java` → **Run as JUnit Test** ✅


### ▶️ Run the main application

- The main entry point of the program is:

- src/main/java/com/library/libronova/LibroNova.java


- From terminal: mvn exec:java -Dexec.mainClass="com.library.libronova.LibroNova"





---

### ▶️ Run the main application

The main entry point of the program is:




---

### Run using IDE (IntelliJ, Eclipse, NetBeans)

- Import or open the project.
- Run all tests by right-clicking on the `TestSuite` or test packages and select "Run as JUnit Test".
- Run the main class or deploy according to your application type.

---

## 📂 Logging

- Logs are saved under `logs/app.log` in your working directory.
- The system auto-creates the `logs` directory if missing.
- Logs cover info, warnings, errors, and audit trails.

---

## 💡 Tips

- Ensure roles exist before creating users to avoid database errors.
- Pass the authenticated user's name to services so audits are accurate.
- Check the working directory if you don’t find the `logs` folder or `app.log`.

---

## ❤️ Thank you for using Libronova!

Feel free to reach out for help or contribute to the project!
