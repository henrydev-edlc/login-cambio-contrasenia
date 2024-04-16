/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.metodos;
import Modelo.usuario;
import Vista.Login;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.JOptionPane;

/**
 *
 * @author carli
 */
public class Controlador implements ActionListener{
    private Login vis;
    private usuario usu;
    private metodos met;
    private LocalDate fec = LocalDate.now();
    
    public Controlador(Login logins,usuario usu,metodos met){
        this.vis=logins;
        this.met=met;
        this.usu=usu;
        this.vis.jbtnAceptar.addActionListener(this);
        
    }
    public void iniciar(){
        vis.setTitle("LOGIN");
        vis.setLocationRelativeTo(null);
        
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        String fecha=""+fec;
        
        if(e.getSource() == vis.jbtnAceptar){
            usu.setLogin(vis.jtxtLogin.getText());
            usu.setPassword(vis.jpasPassword.getText());
            usu.setFech(fecha);
            
            if(met.BusquedaLogin(usu)){
                System.out.println("encontrado");
                JOptionPane.showMessageDialog(null, "conexion exitosa");
                vis.jlblMensaje.setText("");
                
            }else{
                System.out.println("Usuario no encontrado");
                vis.jlblMensaje.setText("Usuario y/o contraseña incorrectos");
            }
        }
    }
    
}
