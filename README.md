# Problem Solutions (Java)

This repository contains solutions for the given coding problems.  
The test allows using **any programming language**, and I have chosen **Java**.

---

## 📌 Language Used
- **Java 17**

---

## 📂 Files
1. **Problem1.java** – Calculator using class (Addition, Subtraction, Multiplication, Division)  
2. **Problem2.java** – Generate first `n` odd numbers series  
3. **Problem3.java** – Generate series where output length is largest odd ≤ input  
4. **Problem4.java** – Count multiples of numbers 1–9 in a given list (using `HashMap`)  

---

## 📝 Problem Descriptions
- **Problem-1:**  
  Input → two numbers `a`, `b`, and an operator (`+,-,*,/`).  
  Output → result of the operation. Implemented using a `Calculator` class.

- **Problem-2:**  
  Input → integer `n`.  
  Output → first `n` odd numbers (e.g., `1, 3, 5, ...`).

- **Problem-3:**  
  Input → integer `a`.  
  Output → first odd numbers until the largest odd ≤ `a`.  
  Example: `a=6 → 1, 3, 5, 7, 9`.

- **Problem-4:**  
  Input → list of numbers (hardcoded as `[1,2,8,9,12,46,76,82,15,20,30]`).  
  Output → dictionary (HashMap) with counts of multiples of 1–9.  
  Example: `{1=11, 2=8, 3=4, 4=4, 5=3, 6=2, 7=0, 8=1, 9=1}`.

---

## ▶️ How to Compile and Run
1. Open a terminal and navigate to the folder containing the files.  
2. Compile a program (example for Problem4):  
   ```bash
   javac Problem4.java
