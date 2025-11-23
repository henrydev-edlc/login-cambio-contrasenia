/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import Controlador.Controlador;
import Modelo.Cuentas;
import Modelo.funciones;
import Modelo.usuario;
import Vista.DatosPersonales;
import Vista.Ventas;
import Vista.vista;
import Vista.menuPrincipal;
import Vista.changePassword;
import Vista.manUsuario;
import javax.swing.JOptionPane;
/**
 *
 * @author enriq
 */
public class principal {
    public static void main(String [] args){
        usuario usu = new usuario();
        funciones fun = new funciones();
        vista vis = new vista();
        Ventas venta=new Ventas();
        menuPrincipal men=new menuPrincipal();
        changePassword change=new changePassword();
        manUsuario mante=new manUsuario();
        Cuentas ct=new Cuentas();
        DatosPersonales dt=new DatosPersonales();
        
        Controlador ctr = new Controlador(vis,usu,fun,men,venta,change,mante,ct,dt);
        ctr.iniciar();
        vis.setVisible(true);             
    }
}
