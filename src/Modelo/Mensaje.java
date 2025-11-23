/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author enriq
 */
public class Mensaje {
    Scanner sc=new Scanner(System.in);
    public void mensaje(){
        String mess;
        JOptionPane.showMessageDialog(null, "Password existente");
    }
}
