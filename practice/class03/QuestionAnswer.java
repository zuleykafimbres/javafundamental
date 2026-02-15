/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package questionanswer;

import java.util.Scanner;

public class QuestionAnswer {
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        
        String answer;
        
        System.out.println("How are you?");
        answer = sc.nextLine();
        
        System.out.println("You are " + answer);
        
        sc.close();
        
    }
    
}
