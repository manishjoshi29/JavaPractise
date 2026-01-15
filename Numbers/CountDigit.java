// Question: Write a Java program to count the total number of digits in a number entered by the user.

import java.util.Scanner;

public class CountDigit {

    public static void main(String[] args) {

        // Preparing to take input from the user
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number : ");
        int n = sc.nextInt(); // Store the user input

        int count = 0; // Initialize a counter to keep track of digits

        // Loop until the number becomes 0
        while(n != 0){
            n = n / 10; // Remove the last digit by dividing by 10
            count++;    // Increase the count for every digit removed
        }
        
        // Print the final count
        System.out.println(" The given number has " + count + " digit");

        sc.close();
    }
}