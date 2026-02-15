/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package threenumbersaverage;

import java.util.Scanner;

public class ThreeNumbersAverage {  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n1, n2, n3;
        double average;
        
        System.out.println("Enter first number:");
        n1 = sc.nextInt();
        
        System.out.println("Enter second number:");
        n2 = sc.nextInt();
        
        System.out.println("Enter third number:");
        n3 = sc.nextInt();
        
        average = (n1 + n2 + n3) / 3;
        
        System.out.println("Average: " + average);
        
        sc.close();        
    }
    
}
