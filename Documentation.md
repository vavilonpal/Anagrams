# Design and Justification of `AnagramFinder`

## Overview
The `AnagramFinder` class is designed to group words that are anagrams of each other.  
It supports two main use cases:
1. **From File** – reading words from a text file (`groupAnagramByFile`).
2. **From List** – processing a list of words provided in memory (`groupAnagramByList`).

This separation improves flexibility: the logic for grouping anagrams remains reusable, regardless of the input source.

---

## Key Design Decisions

### 1. Separation of Concerns
- **File reading** is isolated in the private method `readFile`.
- **Business logic** for grouping anagrams is in two public methods:
    - `groupAnagramByFile(String fileName)`
    - `groupAnagramByList(List<String> words)`

This improves readability and makes testing easier (e.g., we can directly test `groupAnagramByList` without dealing with file I/O).

---

### 2. Anagram Grouping Approach
- Each word is transformed into a **character array**, sorted, and then converted back into a string.
- This sorted string serves as a **key** in a `HashMap`.
- All anagrams share the same sorted representation, so they are grouped under the same key.

**Example**:
- "listen" → "eilnst"
- "silent" → "eilnst"  
  Both map to the same key and are grouped together.

This approach ensures:
- **Simplicity** – easy to implement and understand.
- **Correctness** – guarantees proper grouping.

---

### 3. Data Structures
- **`HashMap<String, List<String>>`** is used for grouping:
    - Keys: sorted character representation of the word.
    - Values: lists of words (anagram groups).

Reasons for choosing `HashMap`:
- **Fast lookups and insertions** (average O(1)).
- **Scalability** for large datasets.

---

### 4. Maintainability and Extensibility
- Clear method responsibilities support future extensions:
    - Adding input sources (e.g., database, API).
    - Changing the grouping logic (e.g., using frequency counts instead of sorting).
- Code is easy to test due to isolated logic.

---

### 5. Performance Considerations
- Sorting each word takes **O(n log n)** time (where `n` = word length).
- For large datasets (e.g., millions of words), this could be expensive. 
#### 5.1 Possible optimizations
- At the moment, the program has the following performance (on the left is given in milliseconds, and the number of words processed from below):
![performance_bar](img.png)
- When processing larger data volumes for example, for 100 billion words, I propose the following opportunities to improve performance:
  - Use **character frequency counts** instead of sorting to build the key.
  - Parallelize processing with **Java Streams** or thread pools.

---

### 6. External Libraries
- Currently, the implementation uses only **Java Standard Library**:
    - `java.util` (HashMap, ArrayList, Arrays).
    - `java.io` (BufferedReader, FileReader).
- This choice ensures:
    - **Portability** – no external dependencies.
    - **Simplicity** – easier maintenance and deployment.
---

## Conclusion
The current design of `AnagramFinder` prioritizes:
- **Maintainability** – modular methods and clear separation of concerns.
- **Scalability** – efficient data structures (`HashMap`) for large datasets.
- **Performance** – reasonable trade-off between simplicity and efficiency.
- **Portability** – no external libraries required.

This approach makes the solution easy to support, extend, and optimize for future needs.
