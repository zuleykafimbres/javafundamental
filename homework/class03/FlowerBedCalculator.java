/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package flowerbedcalculator;

import java.util.Scanner;

public class FlowerBedCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the radius of the floer bed:");
        int radius = sc.nextInt();
        
        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;
        
        System.out.println("Perimeter of the flower bed: " + perimeter);
        System.out.println("Area of the flower bed: " + area);
        sc.close();
    }
    
}
