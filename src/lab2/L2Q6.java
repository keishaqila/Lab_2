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
public class L2Q6 {
    public static void main(String[] args) {
        //Write a program that calculates the energy needed to heat water.
        Scanner sc = new Scanner(System.in);
        System.out.println("Energy needed to heat  water");
        System.out.println("----------------------------");
        
        System.out.print("Enter the amount of water in grams: ");
        double massGram = sc.nextDouble();
        System.out.print("Enter the initial temperature in Fahrenheit: ");
        double initialF = sc.nextDouble();
        System.out.print("Enter the final temperature in Fahrenheit: ");
        double finalF = sc.nextDouble();
        
        double M = massGram / 1000;
        double initialC = (initialF - 32) / 1.8;
        double finalC = (finalF - 32) / 1.8;
        double Q = M * (finalC - initialC)*4184;
        
        System.out.printf("The energy needed is %.6e.\n", Q);
        
    }
}
