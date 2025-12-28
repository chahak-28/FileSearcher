# 🔍 Multithreaded File Searcher (Java)

## 📖 About the Project
This project is a **Java-based multithreaded file searching application** created to **brush up my core Java skills** and to **truly understand multithreading by using it in a real-world scenario**.

Instead of learning Java concurrency only through theory, I applied it to a practical problem where multiple files are searched **in parallel**, making the application faster and more efficient.

---

## 🎯 Why I Built This
- To strengthen **core Java fundamentals**
- To understand **how multithreading actually works in real applications**
- To learn **ExecutorService, Callable, and Future** by implementation
- To see the **performance difference** between single-threaded and multi-threaded execution

---

## ⚙️ What This Application Does
- Takes a **folder path** and a **search keyword**
- Processes each file as a **separate concurrent task**
- Uses a **fixed thread pool** to run tasks in parallel
- Displays:
  - file path  
  - line number  
  - matching content  

This simulates how tools like IDEs and log analyzers search files efficiently.

---

## 🚀 Key Features
- Multithreaded file processing using `ExecutorService`
- Uses `Callable` & `Future` for concurrent task handling
- Thread pool–based execution for better performance
- Clean and simple project structure
- Real-world application of Java multithreading

---

## 🧠 Concepts Practiced & Learned
- Core Java (Collections, Exception Handling)
- Thread lifecycle and thread pools
- ExecutorService and task management
- Callable vs Runnable
- Future and result aggregation
- Applying concurrency safely and effectively

---

## 🛠️ Technologies Used
- Java 17
- Core Java
- ExecutorService
- Callable & Future

---

## ▶️ How to Run
Run the application from command line or IDE.

```bash
java FileSearcher <folder_path> <keyword>
