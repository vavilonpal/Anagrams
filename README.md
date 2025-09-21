# Anagram Group

A simple Java program for grouping word into **anagrams**
The program reads words form an input file and groups them into lists of words containing the same letters.

## Description

**Anagrams** are words than can be  formed using the same  set of letters

Examples:
- `cat`, `act`, `tac`
- `dog`, `god`

This project:
1. Reads a list of word form a text file by lines
2. Groups words by a key (sorted sequence of letters).
3. Returns the result as a list of lists.

---

## Installation and Run

### 1. Clone the repository
```bash
git clone https://github.com/username/anagram-group.git
cd anagram-group
```
### 2. Build - Gradle
```bash
./gradlew build
```
### 2. Run program
After building the project, enter this command to run the base method and replace `<your_file_name>` with the name of the desired file with words:
```bash
java -cp build/classes/java/main Main <your_file_name>.txt
```

