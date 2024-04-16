/**
 *
 * @author carli
 */
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class metodos extends conexion {
    
    public boolean BusquedaLogin(usuario logi){
        
        PreparedStatement ps=null;
        Connection cn = getConexion();
        ResultSet rs = null;
        
        String sql="SELECT * FROM musuario WHERE Login=? and password=?";
        try{
            ps = cn.prepareStatement(sql);
            ps.setString(1, logi.getLogin());
            ps.setString(2, logi.getPassword());
            rs=ps.executeQuery();
            
            if(rs.next()){
                System.out.println(rs.getString("login")+" "+rs.getString("EdoCta"));
                return true;
            }else{
                return false;
            }
           
        }catch(Exception e){
            System.out.println(e);
            return false;
        }finally {
            try{
                cn.close();
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
}
