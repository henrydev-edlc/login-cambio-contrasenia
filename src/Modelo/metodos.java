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
        PreparedStatement ps1 = null;
        Connection cn = getConexion();
        ResultSet rs = null;
        ResultSet rs1 = null;

        String sql = "SELECT * FROM musuario WHERE Login=? and password=?";
        try {
            ps = cn.prepareStatement(sql);
            ps.setString(1, logi.getLogin());
            ps.setString(2, logi.getPassword());
            rs = ps.executeQuery();

            if (rs.next()) {
                if (rs.getString("EdoCta").equals("true")) {
                    System.out.println(logi.getFech());
                    String sql1 = "SELECT * FROM musuario WHERE FecIni<=? and Login=?";
                    ps = cn.prepareStatement(sql1);
                    ps.setString(1, logi.getFech());
                    ps.setString(2, logi.getLogin());
                    rs1 = ps.executeQuery();
                    if (rs1.next()) {
                        sql1 = "SELECT * FROM musuario WHERE FecVen>? and Login=?";
                        ps = cn.prepareStatement(sql1);
                        ps.setString(1, logi.getFech());
                        ps.setString(2, logi.getLogin());
                        rs1 = ps.executeQuery();
                        if (rs1.next()) {
                            System.out.println(rs.getString("login") + " " + rs.getString("EdoCta"));
                            //return true;
                        } else {
                            JOptionPane.showMessageDialog(null, "Cuenta expirada \n"
                                    + "contacte con un admistrador");
                            sql = "UPDATE musuario SET EdoCta='false' WHERE Login=? and password=?";
                            ps = cn.prepareStatement(sql);
                            ps.setString(1, logi.getLogin());
                            ps.setString(2, logi.getPassword());
                            ps.execute();

                            return false;
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Cuenta sin activar \n"
                                + "contacte con un admistrador");
                        return false;
                    }

                    return true;
                } else {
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
