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

public class L2Q4 {
    public static void main(String[] args) {
        // Write a program that converts the seconds to hours, minutes and seconds.
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Time Converter from Seconds");
        System.out.println("---------------------------");
        
        System.out.print("Enter the number in seconds: ");
        int totalSec = sc.nextInt();
        int hour = totalSec/3600;
        int min = (totalSec%3600)/60;
        int sec = totalSec % 60;
        
        System.out.printf("%d seconds is %d hours, %d minutes and %d seconds.\n", totalSec,hour,min,sec);
        
    }
}
