/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package class39cb;

import controller.SignupController;

import view.signup;
/**
 *
 * @author User
 */
public class Class39CB {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      
        signup signupForm = new  signup();                 
        SignupController controller= new SignupController(signupForm);  
        controller.open();  
    }
    
}
