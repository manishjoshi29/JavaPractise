// Question: Write a Java program to check if a number is a Palindrome (reads the same forwards and backwards).

import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a number : ");
        int originalNum = sc.nextInt();

        // We store the original number in a temporary variable
        // This preserves 'originalNum' so we can compare it later
        int temp = originalNum;

        int reverse = 0; 

        // Loop to reverse the number
        while(temp != 0){
            // Extract the last digit and add it to the reversed number
            reverse = (temp % 10) + (reverse * 10);
            
            // Remove the last digit from the temp number
            temp = temp / 10;
        }

        // Compare the original number with the reversed version
        if(originalNum == reverse){
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrome");
        }

        sc.close();
    }
}