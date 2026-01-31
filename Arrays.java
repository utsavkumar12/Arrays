import java.util.Scanner;


public class Arrays {
    public static void main(String[] args) {
    //    int[] marks = new int[3];
    //    marks[0] = 85;
    //      marks[1] = 90;
    //      marks[2] = 78;
    //     //  System.out.println(marks[0]);
    //     //     System.out.println(marks[1]);
    //     //     System.out.println(marks[2]);
    //     for (int i = 0; i <3; i++) {
    //         System.out.println(marks[i]);
    // //     }
    // when the valu are kanown at compile time, you can initialize the array directly:
        int[] marks = {85, 90, 78};
        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);
        }

// user input

    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    int numbers[] = new int[size];
    // input
    for (int i = 0; i < size; i++) {
        numbers[i] = sc.nextInt();
    }
    //  output 
    for (int i = 0; i < size; i++) {
      System.out.println(numbers[i]); 
    }

    // linear search 


    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    int numbers[] = new int[size];
    // input
    for (int i = 0; i < size; i++) {
        numbers[i] = sc.nextInt();
    }
    // search
    int X = sc.nextInt();
    // output
    for (int i = 0; i < numbers.length; i++) {
        if (numbers[i] == X) {
            System.out.println("Element found at index: " + i);
           return; // exit after finding the first occurrence
        }
    }

// maximmum and minimum number in an array

    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    int numbers[] = new int[size];
//    input
    for (int i = 0; i < size; i++) {
        numbers[i] = sc.nextInt();
    }
    int max = Integer.MIN_VALUE;
    int min = Integer.MAX_VALUE;
    
    for (int i = 0; i < numbers.length; i++) {
        if (numbers[i] > max) {
            max = numbers[i];
        }
        if (numbers[i] < min) {
            min = numbers[i];
        }
    }
    System.out.println("Maximum number is: " + max);
    System.out.println("Minimum number is: " + min);


Scanner sc = new Scanner(System.in);
int size = sc.nextInt();
int numbers[] = new int[size];
// input
    for (int i = 0; i < size; i++) {
        numbers[i] = sc.nextInt();
    }
    boolean isAscending = true;
    for (int i = 0; i < numbers.length - 1; i++)
    {
        if (numbers[i] > numbers[i + 1]) {
            isAscending = false;
            break; // No need to check further
        }
    }
    if (isAscending) {
        System.out.println("The array is sorted in ascending order.");
    } else {
        System.out.println("The array is not sorted in ascending order.");

}
}
}