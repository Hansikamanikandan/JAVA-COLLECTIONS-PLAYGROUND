# ◈ JAVA COLLECTIONS PLAYGROUND
### A Universe of Data Structures | Java Collections Framework

<div align="center">

![Collection Universe](https://capsule-render.vercel.app/api?type=venom&height=240&color=0:071B22,45:087E8B,100:42E6B5&text=COLLECTIONS%20UNIVERSE&fontColor=FFFFFF&fontSize=39&fontAlignY=48&animation=fadeIn&stroke=42E6B5&strokeWidth=2)

![Java](https://img.shields.io/badge/JAVA-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Collections](https://img.shields.io/badge/COLLECTIONS-087E8B?style=flat-square)
![Programs](https://img.shields.io/badge/PROGRAMS-08BFA5?style=flat-square)
![Learning](https://img.shields.io/badge/LEARNING-IN_PROGRESS-F59E0B?style=flat-square)

**One language. Multiple data structures. Endless possibilities.**

</div>

---

## ◉ ENTER THE DATA UNIVERSE

Imagine a world where every piece of data has its own place.

Some data needs an ordered sequence. Some needs fast key-value access. Some must never contain duplicates. And some follows the Last-In-First-Out principle.

Welcome to the Java Collections Framework.

This repository explores these structures through eight practical Java programs using built-in collection methods.

---

## ✦ THE COLLECTION GALAXY

<details open>
<summary><b>01 — ARRAYLIST | The Dynamic Storage</b></summary>

<sub>ORDERED DATA · INDEX ACCESS · DYNAMIC SIZE</sub>

**Student Records**

- Insert student names.
- Display original and updated lists.
- Check whether a student exists.
- Sort student names.
- Remove and retrieve elements.

**Integer Operations**

- Store integer values.
- Sort ascending and reverse.
- Find maximum and minimum.
- Search and remove values.

```java
ArrayList<String> students = new ArrayList<>();

students.add("Ananya");
students.add("Bharath");

Collections.sort(students);
System.out.println(students);
```

</details>

<details>
<summary><b>02 — LINKEDLIST | The Connected Chain</b></summary>

<sub>NODE CONNECTIONS · FIRST AND LAST ELEMENTS</sub>

**Fruit Collection**

- Add fruits at the beginning and end.
- Retrieve the first and last fruits.
- Remove first and last elements.
- Check for a particular fruit.

**Float Collection**

- Store floating-point values.
- Insert at both ends.
- Sort values.
- Search and remove values.

```java
LinkedList<String> fruits = new LinkedList<>();

fruits.add("Apple");
fruits.addFirst("Grapes");
fruits.addLast("Pineapple");

System.out.println(fruits);
```

</details>

<details>
<summary><b>03 — STACK | The Vertical Memory</b></summary>

<sub>LIFO · LAST IN, FIRST OUT</sub>

**Programming Language Stack**

- Push language names.
- Peek at the top element.
- Search for a language.
- Pop the latest element.
- Check whether the stack is empty.

**Double Stack**

- Push decimal values.
- Inspect the top value.
- Search and pop elements.
- Display stack size.

```java
Stack<String> languages = new Stack<>();

languages.push("C");
languages.push("Java");
languages.push("Python");

System.out.println(languages.peek());
System.out.println(languages.pop());
```

</details>

<details>
<summary><b>04 — HASHMAP | The Key-Value Network</b></summary>

<sub>KEY-VALUE PAIRS · FAST LOOKUP</sub>

**Student Marks Management**

- Store roll numbers and student details.
- Retrieve records using keys.
- Check keys and values.
- Update existing records.
- Remove records.
- Traverse entries.

```java
HashMap<Integer, String> records = new HashMap<>();

records.put(101, "Ananya - 92");
records.put(102, "Bharath - 85");

System.out.println(records.get(101));
```

</details>

<details>
<summary><b>05 — SET | The Uniqueness Zone</b></summary>

<sub>NO DUPLICATE ELEMENTS</sub>

**Unique Programming Languages**

- Add programming languages.
- Automatically reject duplicates.
- Check whether an element exists.
- Remove elements.
- Display unique elements in sorted order using TreeSet.

```java
Set<String> languages = new HashSet<>();

languages.add("Java");
languages.add("Python");
languages.add("Java");

System.out.println(languages);
```

</details>

---

## ◈ THE COLLECTIONS MAP

A conceptual map of the collection types explored in this repository.

```mermaid
flowchart TD
    A["JAVA COLLECTIONS FRAMEWORK"]

    A --> B["List"]
    A --> C["Set"]
    A --> D["Map"]
    A --> E["Stack"]

    B --> F["ArrayList"]
    B --> G["LinkedList"]

    C --> H["HashSet"]
    C --> I["TreeSet"]

    D --> J["HashMap"]

    E --> K["LIFO Operations"]

    F --> L["Dynamic Indexed Storage"]
    G --> M["Linked Elements"]
    H --> N["Unique Elements"]
    I --> O["Sorted Unique Elements"]
    J --> P["Key-Value Storage"]
    K --> Q["Push · Pop · Peek"]
```

---

## ⌁ HOW EACH STRUCTURE WORKS

### 01. ARRAYLIST — INSERTION AND SORTING

```mermaid
flowchart TD
    A([START]) --> B["Create ArrayList"]
    B --> C["Add Student Names"]
    C --> D["Display Original List"]
    D --> E["Insert More Students"]
    E --> F["Check Student Using contains()"]
    F --> G["Sort Using Collections.sort()"]
    G --> H["Remove Selected Student"]
    H --> I["Display Final List"]
    I --> J([END])
```

### 02. LINKEDLIST — CONNECTION FLOW

```mermaid
flowchart LR
    A["Grapes"] --> B["Apple"]
    B --> C["Mango"]
    C --> D["Banana"]
    D --> E["Pineapple"]
```

`addFirst()` and `addLast()` modify the ends of the list.

### 03. STACK — LIFO VISUALIZATION

```mermaid
flowchart BT
    A["C"]
    B["Java"]
    C["Python"]
    D["JavaScript"]

    A --> B
    B --> C
    C --> D
```

<sub>Conceptual stack: JavaScript is at the top. A pop operation removes it first.</sub>

### 04. HASHMAP — KEY-VALUE RELATIONSHIP

```mermaid
flowchart LR
    A["101"] --> B["Ananya - 92"]
    C["102"] --> D["Bharath - 85"]
    E["103"] --> F["Charan - 88"]
    G["104"] --> H["Divya - 96"]
```

### 05. SET — DUPLICATE FILTER

```mermaid
flowchart TD
    A["Java"] --> D["HashSet"]
    B["Python"] --> D
    C["Java"] --> D
    D --> E["Java"]
    D --> F["Python"]
    D --> G["Duplicates Rejected"]
```

---

## ◈ COLLECTION COMPARISON MATRIX

| Collection | Ordering | Duplicates | Main Concept |
|---|---|---|---|
| ArrayList | Insertion order | Allowed | Indexed access |
| LinkedList | Insertion order | Allowed | Linked sequence |
| Stack | LIFO access | Allowed | Push and pop |
| HashMap | No guaranteed order | Keys unique | Key-value mapping |
| HashSet | No guaranteed order | Not allowed | Uniqueness |
| TreeSet | Sorted order | Not allowed | Sorted uniqueness |

---

## ◈ PROJECT DIRECTORY

```text
JAVA-COLLECTIONS-PLAYGROUND/
│
├── 01_ArrayList_Students/
│   └── ArrayListStudents.java
│
├── 02_ArrayList_Integers/
│   └── ArrayListIntegers.java
│
├── 03_LinkedList_Fruits/
│   └── LinkedListFruits.java
│
├── 04_LinkedList_Floats/
│   └── LinkedListFloats.java
│
├── 05_Stack_Programming_Languages/
│   └── StackProgrammingLanguages.java
│
├── 06_Stack_Doubles/
│   └── StackDoubles.java
│
├── 07_HashMap_StudentMarks/
│   └── HashMapStudentMarks.java
│
├── 08_Set_UniqueLanguages/
│   └── SetUniqueLanguages.java
│
└── README.md
```

---

## ▶ RUN THE PROGRAMS

**Requirement:** Java JDK 8 or later.

Navigate into the required program directory.

```bash
javac ArrayListStudents.java
java ArrayListStudents
```

Each program is independent and uses Java's standard library. No external dependencies are required.

---

## ◈ KNOWLEDGE UNLOCKED

| Concept | Practical Experience |
|---|---|
| Generics | Type-safe collections |
| ArrayList | Dynamic arrays |
| LinkedList | Linked data storage |
| Stack | LIFO processing |
| HashMap | Key-value relationships |
| HashSet | Duplicate prevention |
| TreeSet | Sorted unique elements |
| Collections utility | Sorting and reversing |
| Iteration | Traversing collection data |

---

<div align="center">

![Footer](https://capsule-render.vercel.app/api?type=rect&height=100&color=0:071B22,100:087E8B&text=THE%20DATA%20UNIVERSE&fontColor=FFFFFF&fontSize=25&animation=fadeIn)

**BUILT BY HANSIKA B. M**

[GitHub Profile](https://github.com/Hansikamanikandan)

*Organize data. Understand structures. Think beyond arrays.*

</div>
