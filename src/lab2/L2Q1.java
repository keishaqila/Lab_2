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

public class L2Q1 {
    
    public static void main(String[] args) {
        //Write a program that convert the temperature in degree Fahrenheit to degree Celsius.
        //The program will display the degree Celsius in two decimal places.
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Temperature Converter - Fahrenheit to Celsius");
        System.out.println("---------------------------------------------\n");
        
        System.out.print("Enter the temperature in Fahrenheit: ");
        double tempF = sc.nextDouble();
        double tempC = (tempF - 32)/1.8;
        
        System.out.printf("The temperature " + tempF + "°F in degree Celsius is %.2f°C.\n", tempC);
        
    }    
}