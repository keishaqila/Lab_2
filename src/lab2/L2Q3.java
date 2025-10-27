/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

/**
 *
 * @author keishaqila
 */
import java.util.Random;

public class L2Q3 {
    public static void main(String[] args) {
        //Write a program that generates three random numbers. The range of the random number is 10 to 50. 
        //Display the three numbers, sum of the numbers and the average in two decimal places.
        System.out.println("Random Number Generator (10–50)");
        System.out.println("--------------------------------");

        
        int num1, num2, num3;
        final int MAX = 41;
        Random r = new Random();
        num1 = 10 + r.nextInt(MAX);
        num2 = 10 + r.nextInt(MAX);
        num3 = 10 + r.nextInt(MAX);
        System.out.printf("The numbers are %3d,%3d, and %3d.\n", num1, num2, num3);
        System.out.println("\nSum: " + (num1 + num2 + num3));
        System.out.printf("Average: %.2f\n",(num1 + num2 + num3)/3.0 );
    }
}
