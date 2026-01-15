// Question: Write a Java program to calculate the factorial of a number entered by the user.

import java.util.Scanner;

public class Factorial { 

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a number : ");
        int n = sc.nextInt();

        
        long fact = 1; 

   
        for(int i = 1; i <= n; i++){
            fact = fact * i; 
        }
        
        System.out.println("factorial :" + fact);

        sc.close();
    }
}