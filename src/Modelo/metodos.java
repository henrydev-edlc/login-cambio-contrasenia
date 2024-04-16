/**
 *
 * @author carli
 */
package Modelo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;

public class metodos extends conexion {

    public boolean BusquedaLogin(usuario logi) {

        PreparedStatement ps = null;
        Connection cn = getConexion();
        ResultSet rs = null;

        String sql = "SELECT * FROM musuario WHERE Login=? and password=?";
        try {
            ps = cn.prepareStatement(sql);
            ps.setString(1, logi.getLogin());
            ps.setString(2, logi.getPassword());
            rs = ps.executeQuery();

            if (rs.next()) {
                if(rs.getString("EdoCta").equals(true)){
                System.out.println(rs.getString("login") + " " + rs.getString("EdoCta"));
                
               /* SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

                java.util.Date fecha1 =  formato.parse(rs.getString("FecIni"));
                java.util.Date fecha2 =  formato.parse(rs.getString("FecVen"));
               Date fechaHoy = (Date) formato.parse(logi.getFech());
                    System.out.println(fecha1);
                    System.out.println(fecha2);
                    System.out.println(fechaHoy);
                if (fechaHoy.after(fecha2)) {
                    JOptionPane.showMessageDialog(null, "El estado de la cuenta esta vencido");
                    sql = "UPDATE musuario SET EdoCta=false WHERE Login=? and password=?";
                    ps = cn.prepareStatement(sql);
                    ps.setString(1, logi.getLogin());
                    ps.setString(2, logi.getPassword());
                    ps.execute();
                }else if(fechaHoy.before(fecha1)){
                    JOptionPane.showMessageDialog(null, "Cuenta no activa contacte con un administrador");
                    return false;
                }*/
                return true;
                }else{
                    JOptionPane.showMessageDialog(null, "Estado de cuenta inactivo\n"
                            + "contacte con un administrador");
                    return false;
                }
            } else {
                return false;
            }

        } catch (Exception e) {
            System.out.println(e);
            return false;
        } finally {
            try {
                cn.close();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
