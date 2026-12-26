# GPA Calculator 🎓

A desktop application developed using **Java AWT** to help students calculate their Grade Point Average (GPA) based on subject grades and credit hours.

## 📸 Screenshots

### Main Interface
![GPA Calculator - Main Interface](./screenshots/GPA-Calculator-Home.png)

### GPA Calculation
![GPA Calculator - Calculation Result](./screenshots/GPA-Calculator-Demo.png)

## ✨ Features

- **Add Subjects:** Add new subjects with their names, credit hours, and grades.
- **Delete Subjects:** Remove subjects by name.
- **View Subjects:** Display all added subjects in an organized table.
- **Calculate GPA:** Calculate the weighted GPA based on credit hours.
- **Clear All:** Remove all subjects and reset the application.
- **Input Validation:** Handle empty fields and invalid credit hour values.

## 🛠️ Technologies Used

- Java
- AWT (Abstract Window Toolkit)
- Object-Oriented Programming (OOP)
- ArrayList
- Event Handling (ActionListener)

## 📊 Grade Points System

| Grade | Points |
|-------|--------|
| A | 4.0 |
| B | 3.0 |
| C | 2.0 |
| D | 1.0 |
| F | 0.0 |

## 🧮 GPA Calculation Formula

The application uses a weighted GPA calculation:

**GPA = Total Weighted Points / Total Credit Hours**

Where:

- Weighted Points = Grade Points × Credit Hours.
- Total Weighted Points = Sum of all weighted points.
- Total Credit Hours = Sum of all subject credit hours.

## 📁 Project Structure

```text
Java-GPA-Calculator/
│
├── src/
│   ├── GPACalculator.java
│   └── Subject.java
│
├── screenshots/
│   ├── GPA-Calculator-Home.png
│   └── GPA-Calculator-Demo.png
│
├── .gitignore
└── README.md
```

## ▶️ How to Run

1. Make sure Java JDK is installed on your computer.
2. Clone this repository:

```bash
git clone YOUR_REPOSITORY_URL
```

3. Open the project folder.
4. Compile the Java files:

```bash
javac -d out src/Subject.java src/GPACalculator.java
```

5. Run the application:

```bash
java -cp out GPACalculator
```

## 👩‍💻 Author

**Shahd Akram Elkady**

Computer Science Student | Front-End Developer

---

⭐ If you find this project useful, feel free to star the repository!
