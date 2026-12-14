# Day 7: Methods and Arrays
## 1. Methods
A method is a block of code that performs a specific task and can be called whenever required.

Methods help us:
- Reuse code
- Organize programs
- Avoid repeating the same logic

### Defining and calling a method
```java
static void greet() {
    System.out.println("Hello!");
}

public static void main(String[] args) {
    greet();
}
```
- `static` allows calling the method from `main` without creating an object.
- `void` means the method does not return a value.
- `greet` is the method name.
- `greet()` is a method call.

A method executes only when it is called.
Methods are defined inside a class, but outside other methods.

## 2. Parameters and Arguments
A parameter is a variable declared in a method definition that receives a value.

An argument is the actual value passed when calling the method.

```java
static void greet(String name) {
    System.out.println("Hello, " + name);
}
greet("Anika");
```

Here:
- `String name` is the parameter.
- `"Anika"` is the argument.

## 3. Return Values
A method can return a value using the `return` keyword.
```java
static int add(int a, int b) {
    return a + b;
}
```

Calling the method:
```java
int result = add(10, 20);
System.out.println(result);
```

Output:
```text
30
```
The return type `int` means the method returns an integer.
A `void` method does not return a value.

## 4. Method Overloading
Method overloading means defining multiple methods with the same name but different parameter lists.

```java
static int add(int a, int b) {
    return a + b;
}

static int add(int a, int b, int c) {
    return a + b + c;
}
```
Methods can be overloaded by changing:
- Number of parameters
- Parameter data types
- Order of parameter data types

Changing only the return type is not enough.

## 5. Arrays
An array is a data structure that stores multiple values of the same data type in a fixed-size collection.

### Creating an array
```java
int[] numbers = {10, 20, 30, 40, 50};
```

Or create an array with a fixed size:
```java
int[] numbers = new int[5];
```

An `int` array's default elements are initialized to `0`.

### Array indexing
Array indexes start from 0.
```java
int[] numbers = {10, 20, 30, 40, 50};

System.out.println(numbers[0]); // 10
System.out.println(numbers[2]); // 30
```

The first element is at index 0.
The last valid index is:

```java
array.length - 1
```

### Updating an element
```java
numbers[1] = 99;
```
This changes the element at index 1.

### Array length
```java
System.out.println(numbers.length);
```

The `length` property gives the number of elements in an array.
Accessing an invalid index causes an `ArrayIndexOutOfBoundsException`.

## 6. Traversing an Array
Traversing means visiting each element one by one.

```java
int[] numbers = {10, 20, 30, 40};

for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}
```

Use `i < numbers.length`, not `i <= numbers.length`.

## 7. Sum of Array Elements
```java
int[] numbers = {10, 20, 30, 40};
int sum = 0;
for (int i = 0; i < numbers.length; i++)
{
    sum += numbers[i];
}
System.out.println(sum);
```

Output:
```text
100
```
## 8. Finding the Maximum
```java
int[] numbers = {12, 45, 7, 89, 34};
int max = numbers[0];
for (int i = 1; i < numbers.length; i++)
{
    if (numbers[i] > max)
    {
        max = numbers[i];
    }
}
System.out.println(max);
```

Output:
```text
89
```
Initialize `max` with the first element rather than 0, so the logic also works when all array values are negative.

## 9. Enhanced For Loop
The enhanced for loop, also called the for-each loop, reads array elements without using an index.

```java
int[] numbers = {10, 20, 30, 40};
for (int number : numbers)
{
    System.out.println(number);
}
```
Use a regular `for` loop when you need the index or want to update elements by index.

## Day 7 Key Takeaways
- Methods make code reusable.
- Parameters receive values; arguments are passed values.
- `return` sends a result back to the caller.
- Method overloading uses the same method name with different parameter lists.
- Arrays store multiple values of the same type.
- Array indexing starts at 0.
- `.length` gives the number of array elements.
- Loops can traverse arrays.
- Sum and maximum are common array problems.
- The enhanced for loop is useful when reading each element.
