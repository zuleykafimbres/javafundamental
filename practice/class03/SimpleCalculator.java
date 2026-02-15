/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simplecalculator;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        
        int a;
        int b;
        
        System.out.println("Enter value for a: ");
        a = sc.nextInt();
        
        System.out.println("Enter value for b: ");
        b = sc.nextInt();
        
        int sum = a + b;
        int sub = a - b;
        int mul = a * b;
        double div = (double) a / b;
        
        System.out.println("a + b = " + sum);
        System.out.println("a - b = " + sub);
        System.out.println("a * b = " + mul);
        System.out.println("a / b = " + div);
        
        sc.close();
        
        
    }
    
}
