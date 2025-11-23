/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author enriq
 */
public class Cuentas {

    int cvuser;
    String nombre;
    String login;
    String fecini;
    String fecter;
    boolean cuenta;

    public Cuentas() {

    }

    public Cuentas(int cvuser, String nombre, String login, String fecini, String fecter, boolean cuenta) {
        this.cvuser = cvuser;
        this.nombre = nombre;
        this.login = login;
        this.fecini = fecini;
        this.fecter = fecter;
        this.cuenta = cuenta;
    }

    public int getCvuser() {
        return cvuser;
    }

    public void setCvuser(int cvuser) {
        this.cvuser = cvuser;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getFecini() {
        return fecini;
    }

    public void setFecini(String fecini) {
        this.fecini = fecini;
    }

    public String getFecter() {
        return fecter;
    }

    public void setFecter(String fecter) {
        this.fecter = fecter;
    }

    public boolean isCuenta() {
        return cuenta;
    }

    public void setCuenta(boolean cuenta) {
        this.cuenta = cuenta;
    }
    
}
