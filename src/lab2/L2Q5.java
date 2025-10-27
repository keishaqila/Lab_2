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
public class L2Q5 {
    public static void main(String[] args) {
        //Write a program that generates one random number. 
        //The range of the random number is 0 to 10000. 
        //Display the number and the sum of all the digits in the number.
        System.out.println("Sum of Digits in a Random Number");
        System.out.println("--------------------------------");
        int num = 0;
        final int MAX = 10000;
        Random r = new Random();
        num = r.nextInt(MAX);
        System.out.printf("The number is %5d.\n", num);
        
        int sum = 0;
        sum += num/10000;
        num %= 10000;
        sum += num/1000;
        num %= 1000;
        sum += num/100;
        num %= 100;
        sum += num/10;
        num %= 10;
        sum += num;
        System.out.printf("The sum of the digit is %2d.\n", sum);
    }
}
