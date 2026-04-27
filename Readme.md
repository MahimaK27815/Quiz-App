# 📌 Interactive Quiz Game (Java)
## 🚀 Overview

An interactive console-based Quiz Game built using Java that tests users with multiple-choice questions under a time limit. The application uses Object-Oriented Programming (OOP) principles and includes features like real-time countdown, randomized questions, scoring, and a persistent leaderboard.

## 🎯 Features
🧠 Multiple-choice questions (4 options each)
⏳ Timer for each question (multithreading)
🎲 Randomized questions & subset selection
✅ Instant feedback (Correct / Wrong / Timeout)
📊 Score tracking system
💾 Persistent leaderboard (file-based storage)
🏆 Sorted ranking display
🔁 Play again option

## 🛠️ Tech Stack

### Language: Java

### Concepts Used:
Object-Oriented Programming (OOP)
Multithreading
File Handling
Collections Framework
Exception Handling

## 📂 Project Structure
QUIZ-GAME/
│
├── Main.java        # Entry point
├── Quiz.java        # Core logic (questions, timer, scoring)
├── Question.java    # Question model
├── Player.java      # Player details & score
├── scores.txt       # Leaderboard storage
└── README.md        # Project documentation

## ⚙️ How It Works
User enters their name
Questions are shuffled randomly
A subset of questions is selected
Each question:
Displays options
Starts a countdown timer
Accepts input simultaneously
Score is updated based on answers
Final score is displayed
Score is saved to file
Leaderboard is shown in sorted order

## ▶️ How to Run
🔹 Compile
javac -encoding UTF-8 *.java
🔹 Run
java Main

## 🧪 Sample Output
Enter your name: Mahima

What is 2 + 2?
1. 3
2. 4
3. 5
4. 6

⏳ Time left: 10s
👉 Your answer (1-4): 2
✅ Correct!

🎯 Final Score: 1/1

🏆 Leaderboard:
1. Mahima - 1

## 💡 Key Concepts Demonstrated
✔ Clean OOP design (Separation of concerns)
✔ Multithreading for real-time timer
✔ Input validation & edge case handling
✔ File-based persistence
✔ Dynamic question randomization

## 🚀 Future Enhancements
🎨 GUI version using JavaFX
🌐 Online multiplayer quiz
📂 Load questions from external file/API
🎯 Difficulty levels (Easy/Medium/Hard)
🥇 Top 3 leaderboard highlights
🎨 Colored console output

## 🙌 Acknowledgement

This project was built as part of an internship learning experience to strengthen core Java concepts and build a real-world interactive application.