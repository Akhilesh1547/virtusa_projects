#  Multi-Project Repository: Python, SQL & Java Systems

Welcome to this repository! This repo contains three complete projects across different technologies—Python, SQL, and Java—designed to demonstrate practical problem-solving, clean architecture, and real-world application development.

---

##  Projects Overview

| Project Name | Technology | Description |
|------------|------------|------------|
|  Retail Insights | SQL | Inventory optimization & business analytics |
|  FinSafe | Java | Multi-user transaction validation system |
|  OpsBot | Python | Log analyzer for security monitoring |

---

#  1. Retail Insights (SQL Project)

## 📊Problem
A supermarket chain faced losses due to:
- Overstocking unsold products  
- Running out of high-demand items  

##  Solution
Developed a **Stock Health Report** system to:
- Identify expiring products  
- Detect dead stock  
- Analyze revenue contribution  

##  Features
- Relational schema design (Products, Categories, Sales)
- Expiry detection query
- Dead stock analysis (no sales in 60 days)
- Revenue aggregation using `GROUP BY`

##  Tech Used
- SQL (MySQL)

---

#  2. FinSafe (Java Project)

##  Problem
Digital wallet systems were facing:
- Overdraft issues  
- Lack of validation  
- No proper audit logs  

##  Solution
Built a **multi-user transaction validator system** with persistence and logging.

##  Features
- 👤 Multi-user account system
- 💰 Deposit & Withdraw with validation
- ❌ Custom Exception for insufficient funds
- 📊 Mini statement (last 5 transactions)
- 💾 File-based persistent storage
- 🧾 User-specific audit logging
- 🧩 Modular architecture (service-based design)

##  Tech Used
- Core Java
- OOP Concepts
- Exception Handling
- File Handling

---

#  3. OpsBot (Python Project)

##  Problem
IT teams manually scan thousands of log lines daily to detect:
- Failed login attempts  
- Critical system errors  

##  Solution
Developed an automated log analysis tool to filter and summarize security events.

##  Features
- 📂 Reads log files efficiently
- 🔍 Detects `CRITICAL`, `ERROR`, `FAILED LOGIN`
- 📊 Counts error frequency using dictionary
- 📄 Generates alert report files
- 📁 Displays file size using OS module
- 🧩 Modular structure (parser, analyzer, reporter)

##  Tech Used
- Python
- File Handling
- OS Module
- Regex (optional)

---

#  Key Skills Demonstrated

- Problem Solving using real-world scenarios  
- Data Analysis & SQL Querying  
- Object-Oriented Programming (OOP)  
- Exception Handling & Validation  
- File Handling & Persistence  
- Modular & Scalable Code Design  

---

# Repository Structure


Projects/
│── Retail-Insights-SQL/
│── FinSafe-Java/
│── OpsBot-Python/


---

# Future Enhancements

- 🔗 Integrate SQL + Python for analytics dashboard  
- 🌐 Convert Java project into REST API (Spring Boot)  
- 📊 Build UI dashboards (Streamlit / Web App)  
- 🤖 Add AI-based anomaly detection  

---

#  Author
Akhilesh Rudrabhatla