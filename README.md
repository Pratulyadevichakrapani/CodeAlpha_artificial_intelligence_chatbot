# CodeAlpha_artificial_intelligence_chatbot
# AI Chatbot — Java Project


## 📌 Overview
This project is a **Java-based Artificial Intelligence Chatbot** capable of interactive communication using simple NLP logic and a rule-based learning system. It supports both **console interaction** and a **GUI interface** built using Swing.


## ✨ Features
- Responds to frequently asked questions
- Rule-based NLP response processing
- GUI version available for real-time chatting
- Easy to expand with more trained responses


## 📂 Files Included
- `Chatbot.java` — Core chatbot logic (NLP + rule-based responses)
- `ChatbotGUI.java` — Swing GUI interface for interactive chatting
- `README.md` — Documentation


## ▶️ How to Run (Console Version)
```bash
javac Chatbot.java
java Chatbot
```


## ▶️ How to Run (GUI Version)
```bash
javac Chatbot.java ChatbotGUI.java
java ChatbotGUI
```


## 🧠 How It Works
- User input is converted to lowercase
- Bot checks if input matches known FAQ keywords
- If matched → returns trained answer
- If not matched → returns default learning message


## 💡 Future Improvements
- Add real NLP libraries
- Add machine learning classification
- Add voice input
- Connect to a backend API


## 📎 Notes
This is a beginner-friendly chatbot demonstrating **Java OOP**, **NLP logic**, and **GUI building**. You can easily expand the FAQ responses or integrate APIs.
