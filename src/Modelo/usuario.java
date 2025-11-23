/**
 *
 * @author enriq
 */
package Modelo;


public class usuario {
    
    private String login;
    private String password;
    private String newPassword;
    private String Fech;
    private String nombre;
    private String apepat;
    private String apemat;
    private String alias;
 
   

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFech() {
        return Fech;
    }

    public void setFech(String Fech) {
        this.Fech = Fech;
    }
    
     public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApepat() {
        return apepat;
    }

    public void setApepat(String apepat) {
        this.apepat = apepat;
    }

    public String getApemat() {
        return apemat;
    }

    public void setApemat(String apemat) {
        this.apemat = apemat;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    @Override
    public String toString() {
        return  nombre +  apepat + apemat + alias  ;
    }
    
    
    
    
}
