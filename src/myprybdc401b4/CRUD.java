/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package myprybdc401b4;

import Controlador.Controlador;
import Modelo.metodos;
import Modelo.usuario;
import Vista.Login;

/**
 *
 * @author carli
 */
public class CRUD {
    public static void main(String [] args){
        usuario usu = new usuario();
        metodos met = new metodos();
        Login vis = new Login();
        
        Controlador ctr = new Controlador(vis,usu,met);
        ctr.iniciar();
        vis.setVisible(true);
        
    }
}
