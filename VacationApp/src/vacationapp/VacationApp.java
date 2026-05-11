/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vacationapp;


public class VacationApp {

    
    public static void main(String[] args) {
       DB.connectDB();
        java.awt.EventQueue.invokeLater(() -> new HomePage().setVisible(true));
       
    }
    
}
