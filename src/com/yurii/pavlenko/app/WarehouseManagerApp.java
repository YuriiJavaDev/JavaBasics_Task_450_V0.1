package com.yurii.pavlenko.app;

import java.util.Map;
import java.util.TreeMap;

/**
 * Application for managing warehouse inventory with automatic alphabetical sorting.
 */
public class WarehouseManagerApp {

    public static void main(String[] args) {
        // TreeMap automatically sorts keys alphabetically (the natural order of Strings)
        Map<String, Integer> fruitStock = new TreeMap<>();

        // Adding fruit data
        // We add them in random order to prove that TreeMap sorts them automatically
        fruitStock.put("pear", 6);
        fruitStock.put("apple", 2);
        fruitStock.put("banana", 4);

        // Looping through the records: the order is already alphabetical thanks to TreeMap
        for (Map.Entry<String, Integer> entry : fruitStock.entrySet()) {
            System.out.println("Fruit: " + entry.getKey() + ", Quantity: " + entry.getValue());
        }
    }
}