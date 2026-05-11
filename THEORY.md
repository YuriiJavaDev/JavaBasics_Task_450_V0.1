## Map: HashMap and TreeMap, keys and values.

### 1. Introduction

In real life, we often encounter situations where each unique "key" needs to be associated with a "value." A phone book stores a person's phone number and name, a dictionary associates a word with its translation, and a grade table lists each student's name and corresponding grade.

Java provides the **Map** interface for such tasks. It's a collection that stores key-value pairs.

**Main properties of Map:**

- Each key is unique (duplicates are not allowed).
- One key can only have one value.
- Values can be duplicated.

Let's imagine an analogy. If a list (**List**) is like a line at a cafeteria (everyone stands at their own position, and you can address them by number), then a mapping (**Map**) is like a locker with compartments: each compartment has a number (the key), and each compartment contains something unique (the value).

### 2. Map Interface: Basic Operations

The **Map** interface declares basic methods for working with key-value pairs:

| **Method** | **Description** |
| --- | --- |
| `put(K key, V value)` | Add/replace value by key |
| `get(K key)` | Get value by key |
| `remove(K key)` | Delete a pair by key |
| `containsKey(K key)` | Check if such key exists |
| `containsValue(V value)` | Check if such value exists |
| `size()` | Number of pairs in the map |
| `isEmpty()` | Check if the Map is empty |
| `clear()` | Remove all pairs |

The **K** and **V** types are generic parameters: **K** (Key) is the key type, **V** (Value) is the value type.

### 3. The HashMap Class: Fast Access by Key

#### What is a HashMap?

**HashMap** is the most popular implementation of the **Map** interface. It provides fast access to values by key.

**Important:** **HashMap** does not guarantee the order in which elements are stored! If you add keys in a specific order, they may appear in a different order when iterating over them.

#### How to create a HashMap?

```java
import java.util.HashMap;
import java.util.Map;

public class Example {
    public static void main(String[] args) {
        // Create a map: key is String, value is Integer
        Map<String, Integer> ages = new HashMap<>();
        
        // Add elements
        ages.put("Vasya", 25);
        ages.put("Petya", 30);
        ages.put("Masha", 22);
        
        // Get the value by key
        int vasyaAge = ages.get("Vasya");
        System.out.println("Vasya's age: " + vasyaAge); // 25
        
        // Check for the presence of the key
        if (ages.containsKey("Masha")) {
            System.out.println("Masha is on the list!");
        }
        
        // Remove the element
        ages.remove("Petya");
        
        // Loop through all key-value pairs
        for (String name : ages.keySet()) {
            System.out.println(name + ": " + ages.get(name));
        }
    }
}
```

**Output:**

```
Vasya's age: 25
Masha is on the list!
Vasya: 25
Masha: 22
```

#### HashMap Features

The main thing to remember is that keys in a **HashMap** are always unique. If you add a new element with an existing key, the old value will be replaced with the new one.

Values can be duplicated: several different keys can point to the same value.

Another important point is the order of elements. **HashMap** doesn't care about the order of insertion. When output, entries may be mixed up – this is normal behavior.

### 4. The TreeMap Class: Sorting by Key

Unlike HashMap, the TreeMap class stores elements sorted by key.

#### When to use TreeMap?

When it's important for elements to be sorted in ascending (or descending) order by key. For example, if you want to display a phone book in alphabetical order.

**Example:**

```java
import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {
        Map<String, String> phoneBook = new TreeMap<>();
        
        phoneBook.put("Masha", "+1-900-555-55-55");
        phoneBook.put("Vasya", "+1-900-123-45-67");
        phoneBook.put("Petya", "+1-900-222-33-44");
        
        for (String name : phoneBook.keySet()) {
            System.out.println(name + ": " + phoneBook.get(name));
        }
    }
}
```

**Output:**

```
Vasya: +1-900-123-45-67
Masha: +1-900-555-55-55
Petya: +1-900-222-33-44
```

**Please note:** keys are sorted alphabetically.

### 5. Basic Map Operations

#### Adding and Replacing Elements

```java
Map<String, Integer> scores = new HashMap<>();
scores.put("Anna", 90);
scores.put("Ivan", 85);
scores.put("Anna", 95); // Overwrites the value for "Anna"
```

#### Getting a Value

```java
Integer annaScore = scores.get("Anna"); // 95
Integer unknown = scores.get("Vasya"); // null if there is no such key
```

#### Checking for the Presence of a Key or Value

```java
scores.containsKey("Ivan"); // true
scores.containsValue(85); // true
```

#### Deleting a pair by key

```java
scores.remove("Ivan");
```

#### Map size and clearing

```java
int size = scores.size();
scores.clear(); // Removes all elements
```

### 6. Iterating over Map elements

**Map** is not a list; it has no indices. But you can iterate:

By keys:

```java
for (String key : scores.keySet()) {
    System.out.println("Key: " + key + ", Value: " + scores.get(key));
}
```

By values:

```java
for (Integer value : scores.values()) {
    System.out.println("Value: " + value);
}
```

By key-value pairs (best way):

```java
for (Map.Entry<String, Integer> entry : scores.entrySet()) {
    String key = entry.getKey();
    Integer value = entry.getValue();
    System.out.println(key + " => " + value);
}
```

#### When to use a HashMap and when to use a TreeMap?

**HashMap** is the universal "default" option. If the key order is unimportant and the most important thing is the speed of operations, it is almost always chosen.

**TreeMap** is useful if order is required. It automatically stores keys sorted and allows you to quickly find the minimum/maximum key or work with ranges.

Result: **HashMap** is the default choice in 90% of cases. When data needs to be immediately "in order," we use TreeMap.

### 7. Map Usage Examples

#### Example 1: Phone Book

```java
    Map<String, String> phoneBook = new HashMap<>();
    phoneBook.put("Katya", "+1-999-111-22-33");
    phoneBook.put("Oleg", "+1-999-222-33-44");
    phoneBook.put("Katya", "+1-999-555-66-77"); // Katya's old number will be replaced with the new one
    
    for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
        System.out.println(entry.getKey() + ": " + entry.getValue());
    }
```

**Output:**

```
Oleg: +1-999-222-33-44
Katya: +1-999-555-66-77
```

#### Example 2: Counting Words

Let's say we have a list of words and want to find out how many times each word appears:

```java
import java.util.*;

public class WordCount {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "apple", "pear", "banana", "apple");
        Map<String, Integer> counts = new HashMap<>();
        
        for (String word : words) {
            int oldCount = counts.getOrDefault(word, 0); // if there is no key - 0
            counts.put(word, oldCount + 1);
        }
        
        System.out.println(counts); // {pear=1, apple=3, banana=2}
    }
}
```

### 8. Common Mistakes When Working with Maps

**Mistake №1: Confusion between keys and values.** Beginners often try to get a value by index, like in a list, or forget that keys must be unique. Maps don't have indices—only keys.

**Mistake №2: Using null keys and values.** HashMap allows null keys, but TreeMap does not (it will throw a NullPointerException). Values can be null in both implementations, but this is rarely useful.

**Mistake №3: Expecting an order of elements in a HashMap.** HashMap doesn't guarantee any order. If you need order, use LinkedHashMap (preserves insertion order) or TreeMap (sorts by key).

**Mistake №4: Modifying a Map while iterating.** If you iterate over a Map and simultaneously add or remove elements, a ConcurrentModificationException may occur. For such tasks, use an iterator with the remove() method or special collections.

**Mistake №5: Comparing keys and values with == instead of equals.** Map uses the equals method to compare keys (and values). If you create your own key classes, be sure to override equals and hashCode.
