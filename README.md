# 🚀 Aether – Concurrent Background Job Processing Engine

Aether is a **high-performance concurrent background job processing engine** built in **Java** using the **Executor Framework** and Java Concurrency utilities. It demonstrates how real-world backend systems process asynchronous tasks safely and efficiently using configurable worker pools, thread-safe data structures, retry mechanisms, and scheduling.

---

## 📌 Features

- ✅ Concurrent background job processing
- ✅ Producer–Consumer architecture
- ✅ Configurable worker thread pool using `ExecutorService`
- ✅ Thread-safe job queue using `BlockingQueue`
- ✅ Thread-safe job storage using `ConcurrentHashMap`
- ✅ Atomic metrics using `AtomicInteger`
- ✅ Retry mechanism with **Exponential Backoff**
- ✅ Graceful shutdown of worker threads
- ✅ Scheduled job submission using `ScheduledExecutorService`
- ✅ Multiple job types
    - Email Job
    - PDF Job
    - Image Job
    - Notification Job
- ✅ Job lifecycle management
- ✅ Thread-safe metrics collection

---

# 🏗️ Architecture

```
                    Main
                      │
                      ▼
                JobManager
          ┌────────┼─────────┐
          ▼        ▼         ▼
    JobQueue    Metrics   RetryManager
          │
          ▼
    ExecutorService
          │
          ▼
   ┌───────────────┐
   │ Worker Threads│
   └───────────────┘
          │
          ▼
     Execute Jobs
```

---

# ⚙️ Tech Stack

| Technology | Purpose |
|------------|----------|
| Java 17 | Programming Language |
| ExecutorService | Thread Pool |
| ScheduledExecutorService | Scheduling |
| BlockingQueue | Producer–Consumer Queue |
| ConcurrentHashMap | Thread-safe Storage |
| AtomicInteger | Thread-safe Metrics |
| IntelliJ IDEA | IDE |
| Git | Version Control |
| GitHub | Repository Hosting |

---

# 📂 Project Structure

```
Aether
│
├── src
│
├── enums
│     JobPriority.java
│     JobStatus.java
│
├── exception
│     JobExecutionException.java
│
├── job
│     Job.java
│     AbstractJob.java
│     EmailJob.java
│     PdfJob.java
│     ImageJob.java
│     NotificationJob.java
│
├── manager
│     JobManager.java
│
├── metrics
│     Metrics.java
│
├── queue
│     JobQueue.java
│
├── retry
│     RetryManager.java
│
├── scheduler
│     Scheduler.java
│
├── worker
│     Worker.java
│
├── util
│     IdGenerator.java
│
└── Main.java
```

---

# 🔄 Job Lifecycle

```
             Submit Job
                  │
                  ▼
             Job Queue
                  │
                  ▼
          Worker Thread
                  │
                  ▼
             Execute Job
                  │
         ┌────────┴────────┐
         ▼                 ▼
     Success             Failure
         │                 │
         ▼                 ▼
   Completed        Retry Manager
                           │
                  ┌────────┴────────┐
                  ▼                 ▼
               Success           Failed
```

---

# 📊 Job Status Flow

```
QUEUED
   │
   ▼
RUNNING
   │
   ├──────────────┐
   ▼              ▼
COMPLETED      FAILED
```

---

# 🔁 Retry Mechanism

The retry manager automatically retries failed jobs using **Exponential Backoff**.

Example:

```
Attempt 1

↓

Wait 1 second

↓

Attempt 2

↓

Wait 2 seconds

↓

Attempt 3

↓

Wait 4 seconds
```

This prevents continuous retries and mimics real-world distributed systems.

---

# 🧵 Concurrency Concepts Used

- ExecutorService
- ScheduledExecutorService
- Runnable
- BlockingQueue
- Producer–Consumer Pattern
- ConcurrentHashMap
- AtomicInteger
- Graceful Shutdown
- Thread-safe Programming
- Retry Strategy
- Exponential Backoff

---

# ▶️ How to Run

Clone the repository

```bash
git clone https://github.com/<your-username>/Aether.git
```

Go to project directory

```bash
cd Aether
```

Open the project in **IntelliJ IDEA**.

Run

```
Main.java
```

---
