/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testinputoutput;
import java.util.Scanner;

public class TestInputOutput {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Hello. What is your name?");
    String name = sc.nextLine();
    
    System.out.println("How old are you?");
    int age = sc.nextInt();
    
    System.out.println("Hello " + name);
    System.out.println("You are " + age);
    sc.close();
    }
    
}
