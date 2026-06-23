📘 Day 14 – Lambda & Streams API
==================================

✅ What I learned today

1. Lambda Expressions
   ------------------

Syntax: 
-------

(parameters) -> expression

-> Used with Functional Interfaces (single abstract method)

Example: 
--------

(a, b) -> a + b

code
----

Runnable r = () -> System.out.println("Hello");


2. Stream API
   ----------

-> Sequence of elements supporting functional-style operations

-> Does not modify original data structure


3. Intermediate Operations (Lazy)
   -------------------------------

-> filter(n -> n > 5) → keep only matching

-> map(n -> n * n) → transform each element

-> sorted() → sort elements

-> distinct() → remove duplicates


4. Terminal Operations (Eager)
   ----------------------------

-> collect(Collectors.toList()) → convert to list

-> forEach(System.out::println) → print each

-> count() → count elements

-> reduce(0, (a,b) -> a+b) → combine to single value

-> sum() → for numeric streams


5. Method References (::)
   ----------------------

-> Shortcut for lambdas

Example: 
--------

list.forEach(System.out::println)

6. Practice Task – Filter, Map, Sum
   ---------------------------------

Code
----

List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

int sum = numbers.stream()

    .filter(n -> n % 2 == 0)      // evens

    .map(n -> n * n)              // square

    .reduce(0, Integer::sum);     // sum

System.out.println(sum); // 220


Summary:
=========

Topic							|	Status		|
--------------------------------------------------------|-----------------------|
Lambda Syntax (->) & Functional Interfaces		|	✅ Clear	|
Stream API – create streams				|	✅ Clear	|
Intermediate ops – filter, map, sorted			|	✅ Clear	|
Terminal ops – collect, forEach, count, sum		|	✅ Clear	|
Method References (::)					|	✅ Clear	|
Practice – Filter evens, square, sum			|	✅ Done		|
---------------------------------------------------------------------------------
