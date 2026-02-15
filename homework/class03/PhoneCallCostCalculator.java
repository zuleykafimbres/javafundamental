/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package phonecallcostcalculator;

import java.util.Scanner;

public class PhoneCallCostCalculator {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        double c1, c2, c3;
        int t1, t2, t3;
        
        System.out.println("Enter cost per minute for call 1:");
        c1 = sc.nextDouble();
        System.out.println("Enter duration (minutes) for call 1:");
        t1 = sc.nextInt();
        
        System.out.println("Enter cost per minute for call 2:");
        c2 = sc.nextDouble();
        System.out.println("Enter duration (minutes) for call 2:");
        t2 = sc.nextInt();
        
        System.out.println("Enter cost per minute for call 3:");
        c3 = sc.nextDouble();
        System.out.println("Enter duration (minutes) for call 3:");
        t3 = sc.nextInt();
        
        double cost1 = c1 * t1;
        double cost2 = c2 * t2;
        double cost3 = c3 * t3;
        
        double totalCost = cost1 + cost2 + cost3;
        
        System.out.println("Cost of call 1: " + cost1);
        System.out.println("Cost of call 2: " + cost2);
        System.out.println("Cost of call 3: " + cost3);
        System.out.println("Total cost of all calls: " + totalCost);
        
        sc.close();
    }
    
}
