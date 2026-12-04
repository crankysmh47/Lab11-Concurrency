# SE-314 Software Construction — Lab 11: Concurrency

**Student:** Annan Khan (BESE 15-B, CMS ID: 506644)  
**Course:** SE-314: Software Construction  
**Instructor:** Dr. Sidra Sultana | **Lab Engineer:** Mr. Aftab Farooq  

## Overview

Java implementations for all four tasks of Lab 11 (Concurrency):

1. **Task 1 — Introduction to Multithreading** (`src/lab11/Task1Multithreading.java`)  
   Creates two concurrent threads: one extending `Thread` (prints numbers 1–10) and one implementing `Runnable` (prints squares of 1–10).
2. **Task 2 — Thread Synchronization** (`src/lab11/Task2ThreadSynchronization.java`)  
   Creates three threads that each increment a shared counter 100 times using `synchronized` methods to guarantee a final count of 300 without race conditions.
3. **Task 3 — Concurrent Data Structures** (`src/lab11/Task3ConcurrentDataStructures.java`)  
   Simulates concurrent readers and writers operating on a shared `CopyOnWriteArrayList` without explicit synchronization or `ConcurrentModificationException`.
4. **Task 4 — Simulation of Bank Transaction System** (`src/lab11/Task4BankTransactionSystem.java`)  
   Simulates four concurrent bank clients performing random deposits and withdrawals on a shared `BankAccount`, using `synchronized` methods and `AtomicInteger` counters to guarantee balance integrity.

## Build & Run

```bash
mkdir -p bin
javac -d bin src/lab11/*.java

java -cp bin lab11.Task1Multithreading
java -cp bin lab11.Task2ThreadSynchronization
java -cp bin lab11.Task3ConcurrentDataStructures
java -cp bin lab11.Task4BankTransactionSystem
```
