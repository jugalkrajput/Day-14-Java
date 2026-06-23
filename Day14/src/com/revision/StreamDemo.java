package com.revision;

import java.util.*;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // 1. Filter even numbers and collect to new list
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Evens: " + evens);  // [2, 4, 6, 8, 10]
        
        // 2. Map (square) each number and sum them
        int sumOfSquares = numbers.stream()
                .filter(n -> n % 2 == 0)  // even
                .map(n -> n * n)          // square
                .reduce(0, (a, b) -> a + b);  // sum
        System.out.println("Sum of squares of evens: " + sumOfSquares); // 220
        
        // 3. Alternative way to sum (using mapToInt and sum)
        int sumSquares2 = numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(n -> n * n)
                .sum();
        System.out.println("Using sum(): " + sumSquares2); // 220
        
        // 4. Print all numbers > 5
        System.out.print("Numbers > 5: ");
        numbers.stream()
                .filter(n -> n > 5)
                .forEach(n -> System.out.print(n + " ")); // 6 7 8 9 10 
        
        System.out.println();
        
        // 5. Count of numbers > 5
        long count = numbers.stream()
                .filter(n -> n > 5)
                .count();
        System.out.println("Count > 5: " + count); // 5
    }
}