# ResLife Smart Scheduler

A two-stage Computer Science capstone project that transforms messy student residence submissions—**Maintenance Tickets**, **Room Swaps**, and **Event Bookings**—into a clean, prioritized schedule. Built to consolidate first-year COS101 concepts across **Python**, **Java OOP**, **custom Data Structures**, and **Algorithms**.

---

## Architecture & Pipeline

1. **Stage 1 — Python Data Preprocessor (`python_preprocessor/`):**
   - Reads `data/raw_submissions.csv`, strips whitespace, and normalizes casing and booleans (`yes`/`true`/`1` → `true`).
   - Validates student numbers, request types, Unibell 1 room/venue codes, positive event attendance, and rejects duplicate `(student_number, request_type)` pairs using sets.
   - Outputs clean pipe-delimited records (`REQ-001|...`) to `data/validated_requests.txt` and logs rejected rows with reasons to `data/error_log.txt`.

2. **Stage 2 — Java OOP, Data Structures & Algorithms Engine (`java_engine/`):**
   - **OOP Model (`com.reslife.model`):** Uses a `Prioritizable` interface, an abstract `ResidentRequest` parent class, and three subclasses (`MaintenanceTicket`, `RoomSwapRequest`, `EventBooking`).
   - **Custom Data Structure (`com.reslife.ds`):** Generic singly linked list (`CustomLinkedList<T>`) implemented from scratch with `addFirst`, `addLast`, `remove`, `findByIndex`, and array conversion.
   - **Sorting & Complexity (`com.reslife.algo`):** `RequestSorter` implements **Merge Sort** ($O(n \log n)$) and **Insertion Sort** ($O(n^2)$) with primitive operation counters to compare step counts.
   - **I/O & CLI (`com.reslife.io`, `com.reslife.Main`):** Loads validated records, provides an interactive menu to sort, inspect resolution protocols, resolve requests by ID, and exports `data/final_schedule.txt`.

---

### Performance & Complexity Analysis

For a full Big-O breakdown comparing **Merge Sort** (`O(n log n)`), **Insertion Sort** (`O(n²)`), and the custom `CustomLinkedList<T>` operations, see the [Complexity Analysis](docs/complexity_analysis.md).

---

## UML Class Diagram

![ResLife Smart Scheduler UML](docs/UML.svg)

---

## Project Structure

```text
ResLife-Smart-Scheduler/
├── data/
│   ├── raw_submissions.csv
│   ├── validated_requests.txt
│   ├── error_log.txt
│   └── final_schedule.txt
├── docs/
│   ├── UML.svg
│   └── complexity_analysis.md
├── python_preprocessor/
│   ├── validator.py
│   └── parser.py
├── java_engine/
│   └── src/com/reslife/
│       ├── Main.java
│       ├── model/
│       ├── ds/
│       ├── algo/
│       └── io/
├── .gitignore
├── LICENSE
└── README.md
