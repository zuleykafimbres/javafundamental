/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package userinfo;

import java.util.Scanner;

public class UserInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String name;
        String address;
        
        System.out.println("What is your name?");
        name = sc.nextLine();
        
        System.out.println("Where do you live, " + name + "?");
        address = sc.nextLine();
        
        System.out.println("Name: " + name + ", Address: " + address);
        sc.close();
    }
    
}
