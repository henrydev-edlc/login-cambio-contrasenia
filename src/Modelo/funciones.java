/**
 *
 * @author enriq
 */
package Modelo;

import Modelo.ConexionJDBC;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import Vista.changePassword;
import Vista.menuPrincipal;
import static java.lang.System.exit;
import java.util.ArrayList;
import java.util.List;

public class funciones extends ConexionJDBC {

    changePassword change = new changePassword();
    ConexionJDBC miConexion = new ConexionJDBC();
    menuPrincipal prin = new menuPrincipal();

    Mensaje mess = new Mensaje();
    boolean point1 = true;
    boolean point2 = true;
    // Connection con = miConexion.establecerConexion();
    boolean act = true;

    public boolean BusquedaLogin(usuario logi) {

        PreparedStatement pstt = null;
        Connection cn = miConexion.establecerConexion();
        ResultSet rset = null;
        ResultSet rset1 = null;
        ResultSet rs2 = null;

        String sql = "SELECT * FROM musuario WHERE LogUser=? and PassUser=?";

        try {
            pstt = cn.prepareStatement(sql);
            pstt.setString(1, logi.getLogin());
            pstt.setString(2, logi.getPassword());
            rset = pstt.executeQuery();

            //JOptionPane.showMessageDialog(null, " "+rset);
            if (rset.next()) {
                if (rset.getString("EdoCta").equals("1")) {
                    System.out.println(logi.getFech());
                    String sql1 = "SELECT * FROM musuario WHERE FecIni<=? and LogUser=?";
                    pstt = cn.prepareStatement(sql1);
                    pstt.setString(1, logi.getFech());
                    pstt.setString(2, logi.getLogin());
                    rset1 = pstt.executeQuery();
                    if (rset1.next()) {
                        sql1 = "SELECT * FROM musuario WHERE FecFin>=? and LogUser=?";
                        pstt = cn.prepareStatement(sql1);
                        pstt.setString(1, logi.getFech());
                        pstt.setString(2, logi.getLogin());
                        rs2 = pstt.executeQuery();
                        if (rs2.next()) {
                            //System.out.println(rs.getString("Login") + " " + rs.getString("EdoCta"));
                            //JOptionPane.showMessageDialog(null, (rset.getString("Login") + " " + rset.getString("EdoCta")));
                            act = false;
                            return true;

                        } else {
                            JOptionPane.showMessageDialog(null, "Tu cuenta se ha vencido \n"
                                    + "contacte su admistrador");
                            sql = "UPDATE musuario SET EdoCta='0' WHERE LogUser=? and passUser=?";
                            pstt = cn.prepareStatement(sql);
                            pstt.setString(1, logi.getLogin());
                            pstt.setString(2, logi.getPassword());
                            pstt.execute();
                            prin.setVisible(true);
                            prin.setLocationRelativeTo(null);
                            change.dispose();

                            return false;
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Cuenta por activar \n"
                                + "contacte su admistrador");
                        return false;
                    }

                    // return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Estado de cuenta caducada\n"
                            + "contacte su administrador");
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
        //return true;
    }

    /*public boolean name(usuario logi) {
        PreparedStatement pstt = null;
        Connection cn = miConexion.establecerConexion();
        ResultSet rset = null;

        if (act != true) {
            String sql4 = "SELECT distinct CONCAT( cNombre.DsNombre, ' ', Pater.DsApellido, ' ', Mater.DsApellido, ' (', ctpperson.DsTpPerson, ')') AS DatosPersona \n"
                    + "                     FROM mDtPerson\n"
                    + "                    JOIN cNombre ON mDtPerson.CvNombre = cNombre.CvNombre \n"
                    + "                     JOIN cApellido AS Pater ON mDtPerson.CvApePat = Pater.CvApellido \n"
                    + "                    JOIN cApellido AS Mater ON mDtPerson.CvApeMat = Mater.CvApellido \n"
                    + "                     JOIN ctpperson ON mDtPerson.CvTpPerson = ctpperson.CvTpPerson \n"
                    + "                     JOIN musuario ON mDtPerson.CvPerson = musuario.CvPerson\n"
                    + "                     WHERE musuario.LogUser= ?";

            try {
                pstt = cn.prepareStatement(sql4);
                pstt.setString(1, logi.getLogin());
                rset = pstt.executeQuery();
            } catch (Exception e) {
                System.out.println(e);
                return false;
            } finally {
                try {
                    JOptionPane.showMessageDialog(null, " "+rset);
                    cn.close();
                } catch (Exception e) {
                    System.out.println(e);
                }
            }

        }
        return true ;
    }*/
 /*boolean chec1 = true;
    public boolean newPasswords(usuario pass) {
        PreparedStatement pst = null;
        Connection cn = miConexion.establecerConexion();
        ResultSet res = null;
        ResultSet res1 = null;
        long actual;
        

        String sql = "SELECT*FROM musuario WHERE PassUser!=? LIMIT 1"; //

        //String sql = "SELECT*FROM musuario";
        try {
            pst = cn.prepareStatement(sql);
            pst.setString(1, pass.getPassword());
            res = pst.executeQuery();//aqui se guarda 'charis'
            //JOptionPane.showMessageDialog(null, "Consulta 1");

            String newPass = "" + pass.getNewPassword();
            if (res.next()) {
                //JOptionPane.showMessageDialog(null, "Consulta Verdadero1");
                if (res.getString("PassUser").equals(newPass)) {
                    
                    //mess.mensaje();
                    JOptionPane.showMessageDialog(null, "Password Existente ");
                    chec1 = false;
                    //check1 = false;
                    point1 = false;
                }
            }
            //String sql2="SELECT*FROM musuario WHERE PassUser!=? LIMIT 2,3";
            String sql2 = "SELECT PassUser FROM musuario WHERE PassUser!=? ORDER BY CvUser DESC LIMIT 1";
            pst = cn.prepareStatement(sql2);
            pst.setString(1, pass.getPassword());
            res1 = pst.executeQuery();
            if (res1.next()) {
                //JOptionPane.showMessageDialog(null, "Consulta Verdadero2");
                if (res1.getString("PassUser").equals(newPass)) {
                    
                    JOptionPane.showMessageDialog(null, "Password Existente ");
                    //check1 = false;
                    chec1 = false;
                    point2 = false;
                    //change.txtanterior.setText("");
                }
            }
            
            
            if (point1 == true && point2 == true) {
                String sql3 = "UPDATE musuario set PassUser=? WHERE PassUser=? AND LogUser=?";
                pst = cn.prepareStatement(sql3);
                pst.setString(1, pass.getNewPassword());
                pst.setString(2, pass.getPassword());
                pst.setString(3, pass.getLogin());
                actual = pst.executeLargeUpdate();
                //JOptionPane.showMessageDialog(null, "Password Actualizado ");
                //return false;
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                cn.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
        return true;
    }
    
    /*public boolean msaje(){
        chec1=true;
        
        if(chec1==false){
            JOptionPane.showMessageDialog(null, "Password Existente ");
            
        }  
        return chec1;
    }
    

    public boolean conver(){
        chec1=true;
        return true;
    }*/
    public List listar() {
        PreparedStatement ps = null;
        Connection cn = miConexion.establecerConexion();
        ResultSet rs = null;

        List<Cuentas> datos = new ArrayList<>();
        String sql = "SELECT DISTINCT\n"
                + "	mybdcomp4x00.musuario.CvUser AS \"CvPerson\",\n"
                + "    CONCAT(mybdcomp4x00.cNombre.DsNombre, ' ', mybdcomp4x00.Pater.DsApellido, ' ', mybdcomp4x00.Mater.DsApellido, ' (', mybdcomp4x00.ctpperson.DsTpPerson, ')') AS \"Nombre\",\n"
                + "     mybdcomp4x00.musuario.LogUser  AS\"Login\",\n"
                + "     mybdcomp4x00.musuario.FecIni AS \"FecIni\",\n"
                + "    mybdcomp4x00.musuario.FecFin AS \"FecFin\",\n"
                + "    mybdcomp4x00.musuario.EdoCta AS \"EdoCta\"	\n"
                + "FROM\n"
                + "    mybdcomp4x00.mDtPerson\n"
                + "JOIN\n"
                + "    mybdcomp4x00.cNombre ON mybdcomp4x00.mDtPerson.CvNombre = mybdcomp4x00.cNombre.CvNombre\n"
                + "JOIN\n"
                + "    mybdcomp4x00.cApellido AS Pater ON mybdcomp4x00.mDtPerson.CvApePat = Pater.CvApellido\n"
                + "JOIN\n"
                + "    mybdcomp4x00.cApellido AS Mater ON mybdcomp4x00.mDtPerson.CvApeMat = Mater.CvApellido\n"
                + "JOIN\n"
                + "    mybdcomp4x00.ctpperson ON mybdcomp4x00.mdtperson.CvTpPerson = mybdcomp4x00.ctpperson.CvTpPerson\n"
                + "JOIN\n"
                + "    mybdcomp4x00.musuario ON mybdcomp4x00.mdtperson.CvPerson=mybdcomp4x00.musuario.CvPerson ORDER BY CvUser;";
        try {
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
           
            while (rs.next()) {
                Cuentas cta = new Cuentas();
                cta.setCvuser(rs.getInt(1));
                cta.setNombre(rs.getString(2));
                cta.setLogin(rs.getString(3));
                cta.setFecini(rs.getString(4));
                cta.setFecter(rs.getString(5));
                cta.setCuenta(rs.getBoolean(6));
                datos.add(cta);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return datos;
    }
}
