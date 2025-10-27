/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

/**
 *
 * @author keishaqila
 */
import java.util.Scanner;

public class L2Q2 {
    //Write a program to calculate the monthly payment for car loan. 
    //The following are the inputs of the program. 
    //Output the monthly payment in two decimal places.
    public static void  main(String[]  args) {
        Scanner sc  = new Scanner(System.in);
        
        System.out.println("Car Loan Monthly Payment Calculator");
        System.out.println("-----------------------------------");
        
        System.out.print("Enter the price of the car: ");
        double P = sc.nextDouble();
        System.out.print("Enter the down payment: ");
        double D = sc.nextDouble();
        System.out.print("Enter the interest rate in %: ");
        double R = sc.nextDouble();
        System.out.print("Enter the loan duration in year: ");
        double Y = sc.nextDouble();
        
        double M = (P-D)*(1+R*Y/100)/(Y*12);
        System.out.printf("The monthly payment for car loan is %.2f\n", M);
    }
}
