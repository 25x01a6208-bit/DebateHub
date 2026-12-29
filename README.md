# Debate Hub – Virtual Debate and Discussion Platform

> A structured virtual debate platform built as a college Project-Based Learning (PBL) submission featuring **FOR vs AGAINST** teams, abusive language moderation, self-vote prevention, duplicate-vote prevention, and live discussion results.

| Field | Details |
| :--- | :--- |
| **Project Title** | Debate Hub – Virtual Debate and Discussion Platform |
| **Domain** | Java Programming |
| **Student** | B. Abhishek |
| **College** | Narsimha Reddy Engineering College |
| **Department** | CSE – Cyber Security |

---

## 1. Project Introduction
**Debate Hub** is an interactive debate and discussion platform designed to encourage structured, respectful, and accountable academic discussions. Participants register, select debate topics, join either the **FOR** or **AGAINST** team, post arguments, and vote on strong points while automated policy checks protect the integrity of the debate.

This repository includes:
- **`src/DebateHub.java`** — Complete console-based Java application implementing all PBL rules.
- **`web/` + `server.py`** — Clean localhost web interface mirroring the exact same rules with JSON persistence for live browser demonstrations.

---

## 2. Problem Statement
Online and classroom discussions frequently suffer from:
- Unstructured conversations where opposing viewpoints are difficult to compare.
- Abusive or disrespectful language that discourages healthy participation.
- Unfair voting behavior such as **self-voting** and **duplicate voting**.
- Lack of real-time visibility into team standings and argument rankings.

---

## 3. Project Objectives
1. Provide a structured platform to create categorized debate topics.
2. Organize participants clearly into **FOR** and **AGAINST** teams.
3. Enforce automated **abusive language filtering** with leetspeak normalization.
4. Prevent **self-voting** and **duplicate voting** at the logic/API layer.
5. Display transparent, live discussion threads and voting results.
6. Maintain a clean audit log of blocked policy violations.

---

## 4. Features
- **Create Debate Topics** with category tags and framing descriptions.
- **Register Participants** with unique IDs and department labels, plus instant profile switching for demo/evaluation.
- **Join FOR or AGAINST Teams** per debate topic.
- **Post Arguments** linked to author identity and assigned team.
- **Block Abusive Language** using normalized word-boundary detection (catches basic leetspeak such as `0→o`, `1→i`, `3→e`, `4/@→a`, `5/$→s`).
- **Prevent Self-Voting** (`voterId != authorId`).
- **Prevent Duplicate Voting** (per-argument unique voter set).
- **Live Discussion & Voting Results** with side-by-side FOR/AGAINST columns, vote share bar, leading stance badge, and ranked argument leaderboard.
- **Security Audit Log** tracking blocked abusive posts, self-votes, and duplicate votes.

---

## 5. Folder Structure
```text
DebateHub/
├── .gitignore
├── README.md
├── server.py                  # Zero-dependency localhost web server (mirrors Java rules)
├── run_localhost.bat          # One-click Windows launcher for http://localhost:8000
├── src/
│   └── DebateHub.java         # Complete Java console source code
├── web/
│   ├── index.html             # Debate Hub web interface
│   ├── styles.css             # Responsive UI styles
│   └── app.js                 # Frontend state & REST API client
├── docs/
│   └── PROJECT_OVERVIEW.md    # PBL documentation & viva walkthrough
└── screenshots/
    └── README.md              # Execution screenshots guide
```

---

## 6. Technologies Used
- **Core Project Language:** Java (`java.util`, `java.util.regex`)
- **Localhost Web Interface:** HTML5, CSS3, Vanilla JavaScript (zero external CDN dependencies)
- **Localhost Preview Server:** Python 3 standard library (`http.server`, `json`, `threading`)
- **Data Storage (Web Preview):** Local JSON file (`data/debatehub_data.json`, auto-created)

---

## 7. System Requirements
- **For the Java console program:** JDK 8 or higher (`javac` and `java` on `PATH`)
- **For the localhost web interface:** Python 3.9+ and any modern web browser (Chrome, Edge, Firefox)

---

## 8. Installation Instructions
1. Download or clone the repository:
   ```bash
   git clone https://github.com/<your-username>/DebateHub.git
   cd DebateHub
   ```
   *(Replace `<your-username>` with your GitHub username after uploading.)*

---

## 9. Compilation and Execution Steps

### Option A: Run the Web Interface on `localhost`
From inside `DebateHub/`:
```bash
python server.py
```
Or double-click `run_localhost.bat` on Windows. Then open:
```text
http://localhost:8000
```

### Option B: Compile and Run the Java Program (`DebateHub.java`)
From inside `DebateHub/`:
```bash
javac src/DebateHub.java
java -cp src DebateHub
```

---

## 10. Sample Console Flow
```text
==========================================================
  DEBATE HUB - Virtual Debate and Discussion Platform
  B. Abhishek | CSE - Cyber Security
  Narsimha Reddy Engineering College
==========================================================
1. Register Participant
2. Switch Active Participant
3. Create Debate Topic
4. Join FOR / AGAINST Team
5. Post Argument (Abusive Language Filtered)
6. Vote on Argument (Self & Duplicate Vote Protected)
7. Display Discussion and Voting Results
8. View Moderation & Security Log Summary
0. Exit
```

---

## 11. Future Enhancements
- Replace the Python preview server with a pure Java HTTP/Spring Boot backend and MySQL/PostgreSQL database.
- Add secure user authentication (salted password hashing + session tokens/JWT).
- Add ML/NLP-based toxicity detection alongside keyword filtering.
- Support live WebSocket updates and timed debate rounds with moderator controls.
- Export debate transcripts and voting summaries as PDF reports.

---

## License
Academic PBL project created for **Narsimha Reddy Engineering College (CSE – Cyber Security)**.
