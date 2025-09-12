// Q1. Search if the given element x is present in the array or not and find the index.
// Input: arr[] = {1, 5, 3}
// Output: 9

// Input: arr[] = {1, 5, 3}, x = 5
// Output: 1


public class Main {
public static void main(String[] args) {
int[] arr = {2, 5, 8, 10, 15};
int x = 8;
int index = -1;
for (int i = 0; i < arr.length; i++) {
if (arr[i] == x) {
    index = i;
    break;
    }
}
if (index != -1) {
    System.out.println("Element " + x + " found at index:" + index);
    } 
else {
    System.out.println("Element " + x + " not found in the array.");
        }
    }

}    


// Q2. Calculate the maximum value out of all the elements in the array.
// Input: arr[] = {1, 5, 3}
// Output: 5


public class Main{
public static void main(String[] args) {
int[] arr = {12, 5, 27, 8, 10, 15};
int max = arr[0]; // Assume the first element as the initial maximum
for (int i = 1; i < arr.length; i++) {
if (arr[i] > max) {
    max = arr[i]; // Update max if a larger element is found
        }
    }
System.out.println("Maximum value in the array: " + max);
    }

}

// Q3. Write a program to find the second largest number in the array.
// Input: a[] = {1, 99, 50, 4, 8, 33}
// Output: 50

public class Main {
public static void main(String[] args) {
int[] arr = {1, 99, 50, 4, 8, 33};
int firstMax = Integer.MIN_VALUE;
int secondMax = Integer.MIN_VALUE;
for (int i = 0; i < arr.length; i++) {
    if (arr[i] > firstMax) {
        secondMax = firstMax;
        firstMax = arr[i];
        } 
    else if (arr[i] > secondMax && arr[i] != firstMax){
        secondMax = arr[i]; 
        }
    }
if (secondMax != Integer.MIN_VALUE) {
    System.out.println("Second largest element in the array: " + secondMax);
    } 
else {
    System.out.println("No second largest element found in the array.");
    }
    }
}
