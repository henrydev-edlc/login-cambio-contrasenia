/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.Conexion2;
import Modelo.ConexionJDBC;
import Modelo.Cuentas;
import Modelo.funciones;
import Modelo.usuario;
import Vista.vista;
import Vista.Ventas;
import Vista.menuPrincipal;
import Vista.changePassword;
import Vista.manUsuario;
import Vista.prueba;
import java.awt.Component;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JMenu;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import Vista.DatosPersonales;
import java.awt.Color;
import java.util.Random;

/**
 *
 * @author enriq
 */
public class Controlador implements ActionListener {

    private Controlador ctl;
    private vista vist;
    private usuario usuary;
    private funciones fun;
    private LocalDate fecHoy = LocalDate.now();
    //private entrada entra;
    private Ventas venta;
    private menuPrincipal menup;
    private changePassword change;
    private manUsuario manten;
    private DatosPersonales dt;
    //private prueba prb;
    boolean verf;
    boolean verf2;
    boolean actNO;
    ConexionJDBC miConexion = new ConexionJDBC();
    private Cuentas ct;
    DefaultTableModel modelo = new DefaultTableModel();

    public Controlador(vista vist, usuario usuary, funciones fun, menuPrincipal menup, Ventas venta, changePassword change,
            manUsuario manten, Cuentas ct, DatosPersonales dt) {
        this.vist = vist;
        this.fun = fun;
        this.usuary = usuary;
        this.menup = menup;
        this.venta = venta;
        this.change = change;
        this.manten = manten;
        this.ct = ct;
        this.dt = dt;
        this.vist.jbtnAceptar.addActionListener(this);
        this.vist.jbtnCancel.addActionListener(this);
        this.vist.jbn_salir.addActionListener(this);
        //this.entra.menuventas.addActionListener(this);
        //this.menup.btn_ventas.addActionListener(this);
        //this.menup.btn_cerr.addActionListener(this);
        this.venta.botonsalir.addActionListener(this);
        this.menup.mn_ventas.addActionListener(this);
        this.menup.mn_cerrarsesion.addActionListener(this);
        this.venta.botonMenu.addActionListener(this);
        this.menup.mn_password.addActionListener(this);
        this.menup.mn_manUsuary.addActionListener(this);
        this.change.btn_aceptar.addActionListener(this);
        this.change.btn_cancelar.addActionListener(this);
        this.change.btn_salir.addActionListener(this);
        this.manten.botonNuevo.addActionListener(this);
        this.manten.botonModif.addActionListener(this);
        this.manten.botonConsul.addActionListener(this);
        this.manten.botonCancel.addActionListener(this);
        this.manten.botonBorrar.addActionListener(this);
        this.manten.botonSalir.addActionListener(this);
        this.manten.comboname.addActionListener(this);
        this.manten.btn_mas.addActionListener(this);
        this.dt.btn_regis.addActionListener(this);
        this.dt.btn_salir.addActionListener(this);

        verf = true;
        verf2 = true;
        actNO = true;
    }

    public void iniciar() {
        vist.setTitle("INTERFAZ LOGIN");
        vist.setLocationRelativeTo(null);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String fecha = "" + fecHoy;
        Connection cn = miConexion.establecerConexion();

        //-------------------------CONFIGURACIONES DE LA INTERFAZ(VISTA)----------------------------------------------------
        if (e.getSource() == vist.jbtnAceptar) {
            usuary.setLogin(vist.jtxtLogin.getText());
            usuary.setPassword(vist.txtPassword.getText());
            usuary.setFech(fecha);

            if (fun.BusquedaLogin(usuary)) {
                vist.jlb_UsuaryNot.setText("");

                verf = false;
                verf2 = false;
                menup.setVisible(true);
                menup.setLocationRelativeTo(null);
                this.vist.dispose();
                vist.dispose();

                PreparedStatement ps = null;
                PreparedStatement ps2 = null;
                PreparedStatement ps3 = null;
                ResultSet rs = null;
                ResultSet rs2 = null;
                ResultSet rs3 = null;
                String login = "" + usuary.getLogin();

                String sql = "SELECT distinct CONCAT( cNombre.DsNombre, ' ', Pater.DsApellido, ' ', Mater.DsApellido, ' (', ctpperson.DsTpPerson, ')') AS DatosPersona \n"
                        + "                     FROM mDtPerson\n"
                        + "                    JOIN cNombre ON mDtPerson.CvNombre = cNombre.CvNombre \n"
                        + "                     JOIN cApellido AS Pater ON mDtPerson.CvApePat = Pater.CvApellido \n"
                        + "                    JOIN cApellido AS Mater ON mDtPerson.CvApeMat = Mater.CvApellido \n"
                        + "                     JOIN ctpperson ON mDtPerson.CvTpPerson = ctpperson.CvTpPerson \n"
                        + "                     JOIN musuario ON mDtPerson.CvPerson = musuario.CvPerson\n"
                        + "                     WHERE musuario.LogUser=?";
                try {
                    ps = cn.prepareStatement(sql);
                    ps.setString(1, login);
                    rs = ps.executeQuery();

                    if (rs.next()) {
                        String namecomp = "" + rs.getString("DatosPersona");
                        menup.jlbbienvenida.setText("Bienvenid@ " + namecomp);
                    } else {
                        JOptionPane.showMessageDialog(null, "NO hubo consulta");
                    }

                } catch (Exception ex) {
                    System.out.println(ex);
                }

            } else {

                vist.jlb_UsuaryNot.setText("Usuario o contraseña incorrectos");
                //vist.jlb_UsuaryNot.setText("Usuario o contraseña incorrectos");
                Timer timer = new Timer(2500, new ActionListener() {

                    public void actionPerformed(ActionEvent e) {
                        vist.jlb_UsuaryNot.setText("");
                        ((Timer) e.getSource()).stop();
                    }

                });
                timer.restart();

            }

            vist.jtxtLogin.setText("");
            vist.txtPassword.setText("");

        }

        if (e.getSource() == vist.jbtnCancel) {
            this.vist.jtxtLogin.setText("");
            this.vist.txtPassword.setText("");
        }

        if (e.getSource() == vist.jbn_salir) {
            this.vist.dispose();
        }

        //menuPrincipal men=new menuPrincipal();
        //this.dispose();
        /*if (verf2 != true && e.getSource() == menup.btn_cerr) {
            this.menup.dispose();
        }*/
        if (verf2 != true && e.getSource() == menup.mn_cerrarsesion) {
            this.vist.setVisible(true);
            this.menup.dispose();
        }

        if (verf != true && e.getSource() == menup.mn_ventas) {
            //JOptionPane.showMessageDialog(null, "soy osy");
            venta.setVisible(true);
            //venta.txtnombre.setText(" " + usuary.getLogin());
            venta.txtfecha.setText("" + usuary.getFech());
            this.menup.dispose();
            PreparedStatement ps = null;
            PreparedStatement ps2 = null;
            PreparedStatement ps3 = null;
            ResultSet rs = null;
            ResultSet rs2 = null;
            ResultSet rs3 = null;
            String login = "" + usuary.getLogin();

            String sql = "SELECT distinct CONCAT( cNombre.DsNombre, ' ', Pater.DsApellido, ' ', Mater.DsApellido) AS DatosPersona \n"
                    + "                     FROM mDtPerson\n"
                    + "                    JOIN cNombre ON mDtPerson.CvNombre = cNombre.CvNombre \n"
                    + "                     JOIN cApellido AS Pater ON mDtPerson.CvApePat = Pater.CvApellido \n"
                    + "                    JOIN cApellido AS Mater ON mDtPerson.CvApeMat = Mater.CvApellido \n"
                    + "                     JOIN ctpperson ON mDtPerson.CvTpPerson = ctpperson.CvTpPerson \n"
                    + "                     JOIN musuario ON mDtPerson.CvPerson = musuario.CvPerson\n"
                    + "                     WHERE musuario.LogUser=?";
            try {
                ps = cn.prepareStatement(sql);
                ps.setString(1, login);
                rs = ps.executeQuery();

                if (rs.next()) {
                    String name = "" + rs.getString("DatosPersona");
                    venta.txtnombre.setText("" + name);
                } else {
                    JOptionPane.showMessageDialog(null, "No hubo consulta");
                }
            } catch (Exception ex) {
                System.out.println(ex);
            }

        }

        if (verf2 != true && e.getSource() == venta.botonMenu) {
            this.menup.setVisible(true);
            this.venta.dispose();
        }

        //------------------------------------------------------------------------------------------------------------------
        //----------------CONFIGURACION PARA ABRIR VENTAS, CHANGE PASSWORD Y SALIR EN (MENU)-------
        if (e.getSource() == menup.mn_password) {
            this.change.setVisible(true);
            this.change.setLocationRelativeTo(null);
            this.menup.dispose();
        }

        if (e.getSource() == change.btn_cancelar) {
            change.txtanterior.setText("");
            change.txtnuevo.setText("");
            change.txtrepit.setText("");
        }

        if (e.getSource() == change.btn_salir) {
            this.change.txtanterior.setText("");
            this.change.txtnuevo.setText("");
            this.change.txtrepit.setText("");
            this.menup.setVisible(true);
            this.menup.setLocationRelativeTo(null);
            this.change.dispose();
        }

        boolean check1 = true;

        //---------------------CONFIGUARACION DE BOTON ACEPTAR EN INTERFAZ DE CHANGE_PASSWORD---------------------------------------
        if (e.getSource() == change.btn_aceptar) {
            PreparedStatement pst = null;
            //Connection cn = miConexion.establecerConexion();
            ResultSet res = null;
            ResultSet res1 = null;
            long actual;
            boolean point1 = true;
            boolean point2 = true;
            String log = "" + usuary.getLogin();
            String pas1 = "" + usuary.getPassword();
            //String pas2 = "" + usuary.getNewPassword();

            usuary.setPassword(change.txtanterior.getText());
            usuary.setNewPassword(change.txtnuevo.getText());
            usuary.setNewPassword(change.txtrepit.getText());

            String pasanter = "" + change.txtanterior.getText();
            String pasnew = "" + change.txtnuevo.getText();
            String pasrepit = "" + change.txtrepit.getText();

            if (pasnew.equals("") && pasrepit.equals("") || pasrepit.equals("")) {
                change.jlb_mesaje.setText("Rellena todos los campos");
                point1 = false;
                point2 = false;
                Timer timer = new Timer(1500, new ActionListener() {

                    public void actionPerformed(ActionEvent e) {
                        change.jlb_mesaje.setText("");
                        ((Timer) e.getSource()).stop();
                    }

                });
                timer.restart();

                change.txtanterior.setText("");
                change.txtnuevo.setText("");
                change.txtrepit.setText("");
            } else if (!pasnew.equals(pasrepit)) {
                JOptionPane.showMessageDialog(null, "Datos Incorrectos");
                change.txtanterior.setText("");
                change.txtnuevo.setText("");
                change.txtrepit.setText("");
                point1 = false;

            } else if (pasanter.equals(pasnew)) {
                JOptionPane.showMessageDialog(null, "Datos incorrectos");
                change.txtanterior.setText("");
                change.txtnuevo.setText("");
                change.txtrepit.setText("");
                point1 = false;

            } else if (!pasanter.equals(pas1)) {
                //JOptionPane.showMessageDialog(null, "Password Incorrecto"); //no imprime este mensaje
                change.jlb_mesaje.setText("Datos incorrectos");
                Timer timer = new Timer(800, new ActionListener() {

                    public void actionPerformed(ActionEvent e) {
                        change.jlb_mesaje.setText("");
                        ((Timer) e.getSource()).stop();
                    }

                });
                timer.restart();

                change.txtanterior.setText("");
                change.txtnuevo.setText("");
                change.txtrepit.setText("");

                point1 = false;

            }

            String sql = "SELECT*FROM musuario WHERE PassUser!=? LIMIT 1";
            try {
                pst = cn.prepareStatement(sql);
                pst.setString(1, pasanter);
                res = pst.executeQuery();

                /*
                String pas1 = "" + usuary.getPassword();
                pstt = cn.prepareStatement(sql);
                pstt.setString(1, pas1);
                rset = pstt.executeQuery();*/
                if (res.next()) {
                    if (res.getString("PassUser").equals(pasnew) && point1 == true) {

                        //mess.mensaje();
                        JOptionPane.showMessageDialog(null, "Password Existente ");
                        change.txtanterior.setText("");
                        change.txtnuevo.setText("");
                        change.txtrepit.setText("");
                        //chec1 = false;
                        //check1 = false;
                        point1 = false;
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "no se hizo la consulta1");
                }

                String sql2 = "SELECT PassUser FROM musuario WHERE PassUser!=? ORDER BY CvUser DESC LIMIT 1";
                pst = cn.prepareStatement(sql2);
                pst.setString(1, pasanter);
                res1 = pst.executeQuery();

                if (res1.next()) {
                    //JOptionPane.showMessageDialog(null, "Consulta Verdadero2");
                    if (res1.getString("PassUser").equals(pasnew) && point1 == true) {

                        JOptionPane.showMessageDialog(null, "Password Existente ");
                        change.txtanterior.setText("");
                        change.txtnuevo.setText("");
                        change.txtrepit.setText("");
                        //check1 = false;
                        //chec1 = false;
                        point2 = false;
                        //change.txtanterior.setText("");
                    }
                }

                if (point1 == true && point2 == true) {
                    String sql3 = "UPDATE musuario set PassUser=? WHERE PassUser=? AND LogUser=?";
                    String newcontra = "" + usuary.getNewPassword();
                    pst = cn.prepareStatement(sql3);
                    pst.setString(1, newcontra);
                    pst.setString(2, pasanter);
                    pst.setString(3, log);
                    actual = pst.executeLargeUpdate();
                    change.txtanterior.setText("");
                    change.txtnuevo.setText("");
                    change.txtrepit.setText("");
                    menup.setVisible(true);
                    menup.setLocationRelativeTo(null);
                    change.dispose();
                }

            } catch (Exception ex) {
                System.out.println(ex);
            } finally {
                try {
                    cn.close();
                } catch (Exception ex) {
                    System.out.println(ex);
                }
            }

        }

        //-------------------------CONFIGURACION DEL MANTENIMIENTO DE USUARIO--------------------------------------
        //CONFIGURACION DE PESTAÑA (MANTENIMIENTO DE USUARIO)
        if (e.getSource() == menup.mn_manUsuary) {

            manten.setVisible(true);
            manten.setLocationRelativeTo(null);
            menup.dispose();
            boolean red = true;
            do {
                manten.txtfeinicio.setText(fecha);
                red = false;
            } while (red == true);

            manten.txtcuenta.setText("1");

            boolean blue = true;
            do {
                LocalDate fechini = LocalDate.parse(fecha);
                LocalDate fecfin = fechini.plusDays(10);
                String fectermino = "" + fecfin;
                manten.txtfeterm.setText(fectermino);
                blue = false;
            } while (blue == true);

            PreparedStatement pst = null;
            PreparedStatement pst2;
            PreparedStatement ps4 = null;
            ResultSet rs4 = null;
            ResultSet res = null;
            ResultSet res2 = null;
            String nombrecomple;
            ResultSetMetaData rms;

            //CONSULTA PARA NOMBRES COMPLETOS
            String sql = "SELECT DISTINCT\n"
                    + "    \n"
                    + "    CONCAT(mybdcomp4x00.cNombre.DsNombre, ' ', mybdcomp4x00.Pater.DsApellido, ' ', mybdcomp4x00.Mater.DsApellido, ' (', mybdcomp4x00.ctpperson.DsTpPerson, ')') AS \"Nombre Completo y Tipo de Persona\"\n"
                    + "FROM\n"
                    + "    mybdcomp4x00.mDtPerson\n"
                    + "JOIN\n"
                    + "    mybdcomp4x00.cNombre ON mybdcomp4x00.mDtPerson.CvNombre = mybdcomp4x00.cNombre.CvNombre\n"
                    + "JOIN\n"
                    + "    mybdcomp4x00.cApellido AS Pater ON mybdcomp4x00.mDtPerson.CvApePat = Pater.CvApellido\n"
                    + "JOIN\n"
                    + "    mybdcomp4x00.cApellido AS Mater ON mybdcomp4x00.mDtPerson.CvApeMat = Mater.CvApellido\n"
                    + "JOIN\n"
                    + "    mybdcomp4x00.ctpperson ON mybdcomp4x00.mdtperson.CvTpPerson = mybdcomp4x00.ctpperson.CvTpPerson ";
            //String sql="SELECT * FROM mdtperson";
            try {
                pst = cn.prepareStatement(sql);
                res = pst.executeQuery();
                List<String> nombresCompletos = new ArrayList<>();
                while (res.next()) {
                    nombrecomple = "" + res.getString("Nombre Completo y Tipo de Persona");
                    nombresCompletos.add(nombrecomple);
                    //JOptionPane.showMessageDialog(null, " "+nombre);                    
                }

                for (int i = 0; i < nombresCompletos.size(); i++) {
                    //System.out.println(nombre);
                    manten.comboname.addItem(nombresCompletos.get(i));
                }
                manten.comboname.setEnabled(false);
                manten.comboname.setSelectedIndex(0);

                //AQUI EMPIEZA LA CODIFICACION DE LA TABLA EN (INTERFAZ MANTENIMIENTO DE USUARIO)
                DefaultTableModel modelo = new DefaultTableModel();
                manten.table.setModel(modelo);

                //CONSULTA Y CONFIGURACION DE LA TABLA
                String sql1 = "SELECT DISTINCT\n"
                        + "	CONCAT(mybdcomp4x00.musuario.CvUser) AS \"CvUser\",\n"
                        + "    CONCAT(mybdcomp4x00.cNombre.DsNombre, ' ', mybdcomp4x00.Pater.DsApellido, ' ', mybdcomp4x00.Mater.DsApellido, ' (', mybdcomp4x00.ctpperson.DsTpPerson, ')') AS \"Nombre\",\n"
                        + "     CONCAT(mybdcomp4x00.musuario.LogUser ) AS\"Login\",\n"
                        + "     CONCAT(mybdcomp4x00.musuario.FecIni) AS \"FecIni\",\n"
                        + "    CONCAT(mybdcomp4x00.musuario.FecFin ) AS \"FecFin\",\n"
                        + "    CONCAT(mybdcomp4x00.musuario.EdoCta) AS \"EdoCta\"	\n"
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
                        + "    mybdcomp4x00.musuario ON mybdcomp4x00.mdtperson.CvPerson=mybdcomp4x00.musuario.CvPerson ORDER BY CvUser ASC";

                pst2 = cn.prepareStatement(sql1);
                res2 = pst2.executeQuery();
                //
                /*String cvuser=""+res2.getString("CvUser");
                String nombre=""+res2.getString("Nombre");
                String logn=""+res2.getString("Login");
                String fecini=""+res2.getString("FecIni");
                String feter=""+res2.getString("FecFin");
                String cta=""+res2.getString("EdoCta");
                
                JOptionPane.showMessageDialog(null, " "+cvuser+"  "+nombre+"  "+logn+"  "+fecini+"  "+feter+"  "+cta);*/

                //JOptionPane.showMessageDialog(null, "Paso2");
                ResultSetMetaData md = res2.getMetaData();
                int canti_col = md.getColumnCount();

                //JOptionPane.showMessageDialog(null, " " + canti_col);
                modelo.addColumn("CvUser");
                modelo.addColumn("Nombre");
                modelo.addColumn("Login");
                modelo.addColumn("FecIni");
                modelo.addColumn("FecTer");
                modelo.addColumn("EdoCta");

                //JOptionPane.showMessageDialog(null, "Paso3 ");
                while (res2.next()) {
                    Object[] filas = new Object[canti_col];
                    for (int i = 0; i < canti_col; i++) {
                        filas[i] = res2.getObject(i + 1);
                    }
                    modelo.addRow(filas);
                }

                //JOptionPane.showMessageDialog(null, "Paso4 ");
            } catch (Exception ex) {
                System.out.println(ex);
            }

        }

        //CONFIGURACION DEL BOTON SALIR EN (MANTENIMIENTO DE USUARIO)
        if (e.getSource() == manten.botonSalir) {
            manten.botonNuevo.setText("Nuevo");
            manten.txtlogin.setText("");
            manten.txtPassword.setText("");
            menup.setVisible(true);
            manten.setLocationRelativeTo(null);
            this.manten.dispose();
        }

        //CONFIGURACION DEL BOTON + EN (MANTENIMIENTO DE USUARIO)
        if (e.getSource() == manten.btn_mas) {
            PreparedStatement ps = null;
            PreparedStatement ps2 = null;
            ResultSet rs = null;
            ResultSet rs2 = null;

            Conexion2 conex = new Conexion2();
            Connection cn2 = conex.establecerConexion();

            String sql = "SELECT*FROM user WHERE User=?";
            try {
                ps = cn2.prepareStatement(sql);
                ps.setString(1, usuary.getLogin());
                rs = ps.executeQuery();

                if (rs.next()) {
                    String us = "" + rs.getString("User");
                    //JOptionPane.showMessageDialog(null,"  "+us);
                    if (usuary.getLogin().equals(us)) {
                        dt.setVisible(true);
                        dt.setLocationRelativeTo(null);
                        this.manten.dispose();
                    }
                }
            } catch (Exception ex) {
                System.out.println(ex);
            }

        }

        //CONFIGURACION DEL BOTON REGISTRAR EN (DATOS PERSONALES)
        if (e.getSource() == dt.btn_regis) {
            manten.setVisible(true);
            manten.setLocationRelativeTo(null);
            this.dt.dispose();
        }

        //CONFIGURACION DEL BOTON SALIR EN(DATOS PERSONALES)
        if (e.getSource() == dt.btn_salir) {
            manten.setVisible(true);
            manten.setLocationRelativeTo(null);
            this.dt.dispose();
        }

        //CONFIGURACION DEL BOTON NUEVO1 EN (MANTENIMIENTO DE USUARIO)
        boolean gold = true;
        DefaultTableModel modelo = new DefaultTableModel();
        if (e.getSource() == manten.botonNuevo && manten.botonNuevo.getText().equals("Grabar")) {
            manten.botonNuevo.setText("Nuevo");
            manten.comboname.setEnabled(false);
            //manten.comboname.setSelectedIndex(0);
            //LocalDate fechini = LocalDate.parse(fecha);
            //LocalDate fecfinn = fechini.plusDays(10);
            //String fectermino = "" + fecfinn;
            //manten.txtfeterm.setText(fectermino);
            gold = false;
            PreparedStatement ps = null;
            PreparedStatement ps2 = null;
            PreparedStatement ps3 = null;
            PreparedStatement ps4 = null;
            PreparedStatement ps5 = null;
            PreparedStatement ps6 = null;
            ResultSet rs = null;
            ResultSet rs2 = null;
            ResultSet rs3 = null;
            ResultSet rs4 = null;
            ResultSet rs5 = null;
            ResultSet rs6 = null;

            String login = manten.txtlogin.getText().trim();

            //String fe1 = "" + fecha;
            String fecini = manten.txtfeinicio.getText().trim();
            //String fecini = fecha;

            String fecfin = manten.txtfeterm.getText().trim();
            String cta = manten.txtcuenta.getText().trim();
            String pass = manten.txtPassword.getText().trim();
            //LocalDate date1 = LocalDate.parse(fecha1);
            LocalDate date2 = LocalDate.parse(fecfin);
            int resultado = fecini.compareTo(fecfin);
            boolean longipass = true;
            boolean chec = true;

            if (login.equals("") && pass.equals("") || login.equals("") || pass.equals("")) {
                JOptionPane.showMessageDialog(null, "Rellenar todos los campos");
                manten.txtlogin.setText("");
                manten.txtPassword.setText("");
                chec = false;
            }

            if (pass.length() >= 4) {
                String sql = "SELECT LogUser FROM musuario WHERE LogUser=?";
                try {
                    ps = cn.prepareStatement(sql);
                    ps.setString(1, login);
                    rs = ps.executeQuery();

                    String sql2 = "SELECT PassUser FROM musuario WHERE PassUser=?";
                    ps2 = cn.prepareStatement(sql2);
                    ps2.setString(1, pass);
                    rs2 = ps2.executeQuery();

                    boolean cs1 = rs.next();
                    boolean cs2 = rs2.next();
                    boolean yellow = true;
                    boolean green = true;

                    String fec1 = manten.txtfeinicio.getText();
                    //int fec3=Integer.parseInt(fec1);

                    //int fec2=Integer.parseInt(fecha);
                    /*boolean uno = true;
                    String fec2 = " " + manten.txtfeterm.getText();
                    if (fec1.equals(fec2) && !fec1.equals(fecha)) {
                        JOptionPane.showMessageDialog(null, "Tanto tu fecha inicio y fecha fin es Incorrecto\n"
                                + "porque tu fecha inicio no debe ser inferior de la fecha de tu servidor");
                        uno = false;

                        yellow = false;
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");

                        boolean red = true;
                        do {
                            manten.txtfeinicio.setText(fecha);
                            red = false;
                        } while (red == true);

                        manten.txtcuenta.setText("1");

                        boolean blue = true;
                        do {
                            LocalDate fechini = LocalDate.parse(fecha);
                            LocalDate fecfinn = fechini.plusDays(10);
                            String fectermino = "" + fecfinn;
                            manten.txtfeterm.setText(fectermino);
                            blue = false;
                        } while (blue == true);

                        manten.setVisible(true);
                        manten.setLocationRelativeTo(null);
                        menup.dispose();

                    }*/
                    String com1 = "" + manten.comboname.getSelectedIndex();
                    boolean dan = true;
                    if (com1.equals("0") && green == true) {
                        JOptionPane.showMessageDialog(null, "Selecciona un usuario");

                        yellow = false;
                        //green = false;

                        boolean red = true;
                        do {
                            manten.txtfeinicio.setText(fecha);
                            red = false;
                        } while (red == true);

                        manten.txtcuenta.setText("1");

                        boolean blue = true;
                        do {
                            LocalDate fechini = LocalDate.parse(fecha);
                            LocalDate fecfinn = fechini.plusDays(10);
                            String fectermino = "" + fecfinn;
                            manten.txtfeterm.setText(fectermino);
                            blue = false;
                        } while (blue == true);

                        manten.comboname.setSelectedIndex(0);
                        manten.comboname.setEnabled(false);
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");
                    }

                    boolean dos = true;
                    if (cs1 && cs2 && resultado > 0) {
                        JOptionPane.showMessageDialog(null, "Error en el login, paswword "
                                + "y la fecha inicio no debe ser mayor que la fecha fin");
                        green = false;
                        yellow = false;
                        dos = false;
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");

                        boolean red = true;
                        do {
                            manten.txtfeinicio.setText(fecha);
                            red = false;
                        } while (red == true);

                        manten.txtcuenta.setText("1");

                        boolean blue = true;
                        do {
                            LocalDate fechini = LocalDate.parse(fecha);
                            LocalDate fecfinn = fechini.plusDays(10);
                            String fectermino = "" + fecfinn;
                            manten.txtfeterm.setText(fectermino);
                            blue = false;
                        } while (blue == true);

                        manten.setVisible(true);
                        manten.setLocationRelativeTo(null);
                        menup.dispose();
                    }

                    int resultado2 = fec1.compareTo(fecha);
                    if (resultado2 < 0) {
                        JOptionPane.showMessageDialog(null, "La fecha inicio no debe ser inferior de la fecha de tu servidor");
                        yellow = false;
                        green = false;

                        boolean red = true;
                        do {
                            manten.txtfeinicio.setText(fecha);
                            red = false;
                        } while (red == true);

                        manten.txtcuenta.setText("1");

                        boolean blue = true;
                        do {
                            LocalDate fechini = LocalDate.parse(fecha);
                            LocalDate fecfinn = fechini.plusDays(10);
                            String fectermino = "" + fecfinn;
                            manten.txtfeterm.setText(fectermino);
                            blue = false;
                        } while (blue == true);

                        manten.comboname.setSelectedIndex(0);
                        manten.comboname.setEnabled(false);
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");
                    }

                    if (cs1 && !cs2) {
                        JOptionPane.showMessageDialog(null, "Datos Invalidos en Login");
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");
                        yellow = false;
                        manten.comboname.setSelectedIndex(0);
                    }

                    if (cs1 && cs2 && green == true) {
                        JOptionPane.showMessageDialog(null, "Datos Invalidos en login y password");
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");
                        yellow = false;
                        manten.comboname.setSelectedIndex(0);
                    }

                    if (!cs1 && cs2) {
                        JOptionPane.showMessageDialog(null, "Datos Invalidos en Password");
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");
                        yellow = false;
                        manten.comboname.setSelectedIndex(0);
                    }

                    if (fecini.equals(fecfin) && yellow == true || resultado < 0 && yellow == true) {
                        JOptionPane.showMessageDialog(null, "Datos ingresados");
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");

                        boolean red = true;
                        do {
                            manten.txtfeinicio.setText(fecha);
                            red = false;
                        } while (red == true);

                        manten.txtcuenta.setText("1");

                        boolean blue = true;
                        do {
                            LocalDate fechini = LocalDate.parse(fecha);
                            LocalDate fecfinn = fechini.plusDays(10);
                            String fectermino = "" + fecfinn;
                            manten.txtfeterm.setText(fectermino);
                            blue = false;
                        } while (blue == true);

                        try {

                            manten.table.setModel(modelo);

                            //JOptionPane.showMessageDialog(null, "Paso1");
                            //CONSULTA Y CONFIGURACION DE LA TABLA
                            String sql4 = "SELECT DISTINCT\n"
                                    + "	CONCAT(mybdcomp4x00.musuario.CvUser) AS \"CvUser\",\n"
                                    + "    CONCAT(mybdcomp4x00.cNombre.DsNombre, ' ', mybdcomp4x00.Pater.DsApellido, ' ', mybdcomp4x00.Mater.DsApellido, ' (', mybdcomp4x00.ctpperson.DsTpPerson, ')') AS \"Nombre\",\n"
                                    + "     CONCAT(mybdcomp4x00.musuario.LogUser ) AS\"Login\",\n"
                                    + "     CONCAT(mybdcomp4x00.musuario.FecIni) AS \"FecIni\",\n"
                                    + "    CONCAT(mybdcomp4x00.musuario.FecFin ) AS \"FecFin\",\n"
                                    + "    CONCAT(mybdcomp4x00.musuario.EdoCta) AS \"EdoCta\"	\n"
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
                                    + "    mybdcomp4x00.musuario ON mybdcomp4x00.mdtperson.CvPerson=mybdcomp4x00.musuario.CvPerson ORDER BY CvUser";

                            ps3 = cn.prepareStatement(sql4);
                            rs3 = ps3.executeQuery();

                            //JOptionPane.showMessageDialog(null, "Paso2");
                            ResultSetMetaData md = rs3.getMetaData();
                            int canti_col = md.getColumnCount();

                            //JOptionPane.showMessageDialog(null, " " + canti_col);
                            modelo.addColumn("CvUser");
                            modelo.addColumn("Nombre");
                            modelo.addColumn("Login");
                            modelo.addColumn("FecIni");
                            modelo.addColumn("FecTer");
                            modelo.addColumn("EdoCta");

                            //JOptionPane.showMessageDialog(null, "Paso3 ");
                            while (rs3.next()) {
                                Object[] filas = new Object[canti_col];
                                for (int i = 0; i < canti_col; i++) {
                                    filas[i] = rs3.getObject(i + 1);
                                }
                                modelo.addRow(filas);
                            }

                            int cvuser = 0;
                            int ncv;
                            int res = 0;
                            int i;
                            String sql5 = "SELECT CvUser FROM musuario ORDER BY CvUser DESC LIMIT 1";
                            ps4 = cn.prepareStatement(sql5);
                            rs4 = ps4.executeQuery();

                            if (rs4.next()) {
                                cvuser = Integer.parseInt(rs4.getString("CvUser"));

                            }

                            ncv = cvuser + 1;
                            //JOptionPane.showMessageDialog(null, "" + cvuser);
                            for (i = cvuser; i < ncv; i++) {
                                System.out.println();
                            }
                            res = i;

                            modelo.addRow(new Object[]{res, manten.comboname.getSelectedItem().toString(), login, fecini, fecfin, cta});
                            manten.table.setModel(modelo);

                            /*CONSULTAR CVPERSON
                            String cvperson = "SELECT DISTINCT CvPerson FROM mDtPerson \n"
                                    + " JOIN cnombre ON mDtPerson.Cvnombre=cnombre.Cvnombre\n"
                                    + " where cnombre.Dsnombre=?  order by CvPerson asc limit 1";
                            ps6 = cn.prepareStatement(cvperson);
                            ps6.setString(1, login);
                            rs6 = ps6.executeQuery();

                            /////////////////////////////////////CVPERSON EN AIRE//////////////////////////////////////////
                            int cvper2;
                            if (rs6.next()) {
                                cvper2 = Integer.parseInt(rs6.getString("CvPerson"));
                                //JOptionPane.showMessageDialog(null, " "+cvper2);
                            } else {
                                //JOptionPane.showMessageDialog(null, "No hubo consulta man");

                                Random random = new Random();
                                cvper2 = random.nextInt(13) + 1;
                            }
                             *////////////////////////////////////////////////////////////////////////////////////////////////
                            String nameselec = "" + manten.comboname.getSelectedItem().toString();

                            String[] partes = nameselec.split(" ");
                            String nombre = partes[0];

                            PreparedStatement ps7 = null;
                            ResultSet rs7 = null;
                            //JOptionPane.showMessageDialog(null, "ES EL: "+nombre);
                            String cvper = "SELECT DISTINCT\n"
                                    + "	CONCAT(mybdcomp4x00.mdtperson.CvPerson) AS \"CvPerson\"\n"
                                    + "FROM\n"
                                    + "    mybdcomp4x00.mDtPerson\n"
                                    + "JOIN\n"
                                    + "    mybdcomp4x00.cNombre ON mybdcomp4x00.mDtPerson.CvNombre = mybdcomp4x00.cNombre.CvNombre\n"
                                    + "WHERE mybdcomp4x00.cnombre.DsNombre=? ORDER BY CvPerson DESC LIMIT 1";
                            ps7 = cn.prepareStatement(cvper);
                            ps7.setString(1, nombre);
                            rs7 = ps7.executeQuery();

                            int numeroCvPerson = 0;
                            if (rs7.next()) {
                                numeroCvPerson = rs7.getInt("CvPerson");
                            }

                            //INSERTAR DATOS EN LA TABLA MUSUARIO EN DB
                            String insert = "INSERT INTO musuario(CvUser,CvPerson,LogUser,PassUser,fecIni,fecFin,EdoCta) VALUES (?,?,?,?,?,?,?)";
                            ps5 = cn.prepareStatement(insert);
                            ps5.setInt(1, res);
                            ps5.setInt(2, numeroCvPerson);
                            ps5.setString(3, login);
                            ps5.setString(4, pass);
                            ps5.setString(5, fecini);
                            ps5.setString(6, fecfin);
                            ps5.setString(7, cta);
                            ps5.executeUpdate();

                        } catch (Exception ex) {
                            System.out.println(ex);
                        }

                    } else if (yellow == true && resultado > 0 || resultado > 0 && dos == true) {
                        JOptionPane.showMessageDialog(null, "Fecha Inicio no debe ser superior a la fecha Fin");
                        manten.txtlogin.setText("");
                        manten.txtPassword.setText("");
                        manten.comboname.setSelectedIndex(0);

                        boolean red = true;
                        do {
                            manten.txtfeinicio.setText(fecha);
                            red = false;
                        } while (red == true);

                        manten.txtcuenta.setText("1");

                        boolean blue = true;
                        do {
                            LocalDate fechini = LocalDate.parse(fecha);
                            LocalDate fecfinn = fechini.plusDays(10);
                            String fectermino = "" + fecfinn;
                            manten.txtfeterm.setText(fectermino);
                            blue = false;
                        } while (blue == true);
                        //manten.txtfeterm.setText("");
                        // manten.txtcuenta.setText("");
                    }

                } catch (Exception ex) {
                    System.out.println(ex);
                }
            } else if (pass.length() < 4 && chec == true) {
                JOptionPane.showMessageDialog(null, "La contraseña debe tener al menos 4 caracteres");
                manten.txtPassword.setText("");
            }

        }

        //CONFIGURACION DEL BOTON NUEVO2 EN (MANTENIMIENTO DE USUARIO)
        if (e.getSource() == manten.botonNuevo && manten.botonNuevo.getText().equals("Nuevo") && gold == true) {
            manten.botonNuevo.setText("Grabar");
            manten.comboname.setEnabled(true);
        }

        //CONFIGURACION DEL BOTON MODIFICAR2 EN (MANTENIMIENTO DE USUARIO)   ----pendiente    
        String pasw = "";
        boolean grey = true;
        if (e.getSource() == manten.botonModif && manten.botonModif.getText().equals("Modifi")) {
            DefaultTableModel model = (DefaultTableModel) manten.table.getModel();
            int filaSeleccionada = manten.table.getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(null, "Selecciona una fila");
            } else {
                PreparedStatement ps = null;
                PreparedStatement ps2 = null;
                PreparedStatement ps3 = null;
                PreparedStatement ps4 = null;
                ResultSet rs = null;
                ResultSet rs2 = null;
                ResultSet rs3 = null;
                ResultSet rs4 = null;
                grey = false;
                manten.botonModif.setText("Guardar");
                manten.comboname.setEnabled(true);

                Object Cvuser = model.getValueAt(filaSeleccionada, 0);
                Object nombre = model.getValueAt(filaSeleccionada, 1);
                Object login = model.getValueAt(filaSeleccionada, 2);
                Object fecini = model.getValueAt(filaSeleccionada, 3);
                Object fecfin = model.getValueAt(filaSeleccionada, 4);
                Object cta = model.getValueAt(filaSeleccionada, 5);
                //Object cc=model.setValueAt(cta, filaSeleccionada, filaSeleccionada)

                //String cvperson3=" "+cvperson;
                String cvuser2 = "" + Cvuser;
                String nombre2 = "" + nombre;
                String login2 = "" + login;
                String fecini2 = "" + fecini;
                String fecfin2 = "" + fecfin;
                String cta2 = "" + cta;

                try {

                    String cvpersoname = "SELECT DISTINCT\n"
                            + "    \n"
                            + "    CONCAT(mybdcomp4x00.cNombre.DsNombre, ' ', mybdcomp4x00.Pater.DsApellido, ' ', mybdcomp4x00.Mater.DsApellido, ' (', mybdcomp4x00.ctpperson.DsTpPerson, ')') AS \"Nombre Completo y Tipo de Persona\"\n"
                            + "FROM\n"
                            + "    mybdcomp4x00.mDtPerson\n"
                            + "JOIN\n"
                            + "    mybdcomp4x00.cNombre ON mybdcomp4x00.mDtPerson.CvNombre = mybdcomp4x00.cNombre.CvNombre\n"
                            + "JOIN\n"
                            + "    mybdcomp4x00.cApellido AS Pater ON mybdcomp4x00.mDtPerson.CvApePat = Pater.CvApellido\n"
                            + "JOIN\n"
                            + "    mybdcomp4x00.cApellido AS Mater ON mybdcomp4x00.mDtPerson.CvApeMat = Mater.CvApellido\n"
                            + "JOIN\n"
                            + "    mybdcomp4x00.ctpperson ON mybdcomp4x00.mdtperson.CvTpPerson = mybdcomp4x00.ctpperson.CvTpPerson ";

                    ps4 = cn.prepareStatement(cvpersoname);
                    rs4 = ps4.executeQuery();

                    int conta = 0;
                    int conta2 = 0;
                    String nameobtenida = " ";
                    while (rs4.next()) {
                        nameobtenida = rs4.getString("Nombre Completo y Tipo de Persona");
                        if (nameobtenida.equals(nombre)) {
                            //JOptionPane.showMessageDialog(null, "nombre:  "+nombre);
                            //JOptionPane.showMessageDialog(null, "nameobtenida:  "+nameobtenida);                            
                            conta2 = conta + 1;
                            //JOptionPane.showMessageDialog(null, "conta:  " + conta2);

                            conta = 0;
                        } else {
                            conta++;
                        }
                    }

                    String sql2 = "SELECT CvPerson,PassUser FROM musuario WHERE LogUser=?";
                    ps2 = cn.prepareStatement(sql2);
                    ps2.setString(1, login2);
                    rs2 = ps2.executeQuery();

                    String cvperson2 = "";

                    if (rs2.next()) {
                        cvperson2 = rs2.getString("CvPerson");
                        pasw = rs2.getString("PassUser");
                        //JOptionPane.showMessageDialog(null, " "+pasw);
                        //hacer una consulta del nombre
                        manten.comboname.setSelectedIndex(conta2); //poner aqui
                        manten.txtlogin.setText(login2);
                        manten.txtPassword.setText(pasw);
                        manten.txtfeinicio.setText(fecini2);  //es posible que sea fecini2
                        manten.txtfeterm.setText(fecfin2);
                        manten.txtcuenta.setText(cta2);
                        manten.botonModif.setBackground(Color.GREEN);
                    }
                    ////---------

                } catch (Exception ex) {
                    System.out.println(ex);
                }
            }

        }

        ////////////////////CONFIGURACION DEL BOTON MODIFICAR1 EN (MANTENIMIENTO DE USUARIO)/////////////////////////////////////////////        
        if (e.getSource() == manten.botonModif && manten.botonModif.getText().equals("Guardar") && grey == true) {
            PreparedStatement ps = null;
            PreparedStatement ps2 = null;
            PreparedStatement ps3 = null;
            PreparedStatement ps4 = null;
            PreparedStatement ps5 = null;
            ResultSet rs = null;
            ResultSet rs2 = null;
            ResultSet rs3 = null;
            ResultSet rs4 = null;
            ResultSet rs5 = null;

            modelo = (DefaultTableModel) manten.table.getModel();
            int filaSeleccionada = manten.table.getSelectedRow();
            Object Cvuser = modelo.getValueAt(filaSeleccionada, 0);
            Object nombre = modelo.getValueAt(filaSeleccionada, 1);
            Object login = modelo.getValueAt(filaSeleccionada, 2);
            Object fecini = modelo.getValueAt(filaSeleccionada, 3);
            Object fecfin = modelo.getValueAt(filaSeleccionada, 4);
            Object cta = modelo.getValueAt(filaSeleccionada, 5);
            //Object cc=model.setValueAt(cta, filaSeleccionada, filaSeleccionada)

            String cvuser2 = "" + Cvuser;
            String nombre2 = "" + nombre;
            String login2 = "" + login;
            String fecini2 = "" + fecini;
            String fecfin2 = "" + fecfin;
            String cta2 = "" + cta;

            String txtlogin = manten.txtlogin.getText().trim();
            String txtpass = manten.txtPassword.getText().trim();
            String pasw2 = "";
            try {
                String sql2 = "SELECT PassUser FROM musuario WHERE LogUser=?";
                ps5 = cn.prepareStatement(sql2);
                ps5.setString(1, login2);
                rs5 = ps5.executeQuery();

                if (rs5.next()) {
                    pasw2 = rs5.getString("PassUser");
                } else {
                    JOptionPane.showMessageDialog(null, "No hbo consulta en Passw2");
                }

            } catch (Exception ex) {
                System.out.println(ex);
            }

            String nameselecc = "" + manten.comboname.getSelectedItem();
            if (nombre.equals(nameselecc) && login2.equals(manten.txtlogin.getText().trim()) && pasw2.equals(manten.txtPassword.getText().trim()) && fecini2.equals(manten.txtfeinicio.getText().trim()) && fecfin2.equals(manten.txtfeterm.getText().trim()) && cta2.equals(manten.txtcuenta.getText().trim())) {
                manten.botonModif.setText("Modifi");
                manten.botonModif.setBackground(Color.WHITE);
                manten.txtlogin.setText("");
                manten.txtPassword.setText("");

                boolean red = true;
                do {
                    manten.txtfeinicio.setText(fecha);
                    red = false;
                } while (red == true);

                boolean blue = true;
                do {
                    LocalDate fechini = LocalDate.parse(fecha);
                    LocalDate fecfinn = fechini.plusDays(10);
                    String fectermino = "" + fecfinn;
                    manten.txtfeterm.setText(fectermino);
                    manten.txtcuenta.setText("1");
                    blue = false;
                } while (blue == true);

                manten.comboname.setSelectedIndex(0);
                manten.comboname.setEnabled(false);
            } else {
                manten.botonModif.setText("Modifi");
                manten.botonModif.setBackground(Color.WHITE);

                Object nombreseleccionada = manten.comboname.getSelectedItem();
                Object login3 = manten.txtlogin.getText();
                Object pass3 = manten.txtPassword.getText();
                Object fecini3 = manten.txtfeinicio.getText();
                //Object fecini3=manten
                Object fecfin3 = manten.txtfeterm.getText();

                String nombreseleccionada2 = "" + nombreseleccionada;
                String login4 = "" + login3;
                String fecini4 = "" + fecini3;
                String pass4 = "" + pass3;
                String fecfin4 = "" + fecfin3;

                try {
                    String sql3 = "SELECT CvPerson,PassUser FROM musuario WHERE LogUser=?";
                    ps2 = cn.prepareStatement(sql3);
                    ps2.setString(1, login2);
                    rs2 = ps2.executeQuery();

                    String cvperson2 = "";
                    if (rs2.next()) {
                        cvperson2 = rs2.getString("CvPerson");
                        pasw = rs2.getString("PassUser");
                    }

                    String verifpass = "" + manten.txtPassword.getText().trim();

                    String sql = "SELECT LogUser FROM musuario WHERE LogUser!=?";//P

                    ps3 = cn.prepareStatement(sql);
                    //ps3.setString(1, login4);
                    ps3.setString(1, login2);
                    rs = ps3.executeQuery();

                    String sqlLogin = "";
                    boolean cons1 = true;
                    boolean cons2 = true;

                    while (rs.next()) {
                        sqlLogin = rs.getString("LogUser");
                        //JOptionPane.showMessageDialog(null, " "+sqlLogin);
                        if (login4.equals(sqlLogin)) {
                            cons1 = false;
                        }
                    }

                    String sql8 = "SELECT PassUser FROM musuario WHERE PassUser!=?";//P
                    ps4 = cn.prepareStatement(sql8);
                    //ps4.setString(1, verifpass);
                    ps4.setString(1, pasw2);
                    rs4 = ps4.executeQuery();

                    String sqlPasw = "";
                    while (rs4.next()) {
                        sqlPasw = rs4.getString("PassUser");
                        //JOptionPane.showMessageDialog(null, " "+sqlPasw);
                        if (verifpass.equals(sqlPasw)) {
                            cons2 = false;
                        }
                    }
                    /*if(rs4.next()){
                        String res2=rs4.getString("PassUser");
                        JOptionPane.showMessageDialog(null, " "+res2);
                    }*/

                    int resultado = fecini4.compareTo(fecfin4);
                    boolean pencel = true;
                    boolean water = true;
                    //String fec1 = manten.txtfeinicio.getText();
                    int resultado2 = fecini4.compareTo(fecha);
                    boolean verfec = true;

                    if (fecini2.equals(fecini4)) {//abria que comentar esto
                        verfec = false;
                    } else {
                        verfec = true;
                    }

                    if (manten.txtlogin.getText().equals("") && manten.txtPassword.getText().equals("")) {
                        JOptionPane.showMessageDialog(null, "Rellena los campos vacios");
                        pencel = false;
                        water = false;
                    }

                    //****************************************LOGIN Y PASSWORD********************************************
                    if (cons1 == false && cons2 == false && resultado > 0) {

                        if (resultado2 < 0) {
                            JOptionPane.showMessageDialog(null, "Login y Password Existente");
                            JOptionPane.showMessageDialog(null, "Tu fecha inicio no debe ser inferior que la fecha de tu servidor");
                            JOptionPane.showMessageDialog(null, "y la fecha inicio no debe ser mayor que la fecha fin");
                        } else {
                            JOptionPane.showMessageDialog(null, "Login y Password Existente \n"
                                    + "y la fecha inicio no debe ser mayor de la fecha fin");
                        }
                        pencel = false;
                    }

                    //String fec2 = manten.txtfeterm.getText();
                    if (cons1 == false && cons2 == false && pencel == true) {

                        if (resultado2 < 0 && verfec == true) {
                            //JOptionPane.showMessageDialog(null, " " + fecini4);
                            //JOptionPane.showMessageDialog(null, " " + fecfin4);

                            if (fecfin4.equals(fecini4)) {
                                JOptionPane.showMessageDialog(null, "Login y Password Existente");

                                JOptionPane.showMessageDialog(null, "Tu fecha inicio no debe ser inferior a la fecha de tu servidor");
                                JOptionPane.showMessageDialog(null, "y tu fecha fin es incorrecta, ya que es lo mismo que la fecha inicio");

                            } else if (resultado > 0) { //este if es nuevo                            
                                JOptionPane.showMessageDialog(null, "Login y Password Existente");
                                JOptionPane.showMessageDialog(null, "Tu fecha inicio no debe ser inferior a la  fecha de tu servidor");
                                JOptionPane.showMessageDialog(null, "y la fecha inicio no debe ser mayor que la fecha fin");
                            } else {
                                JOptionPane.showMessageDialog(null, "Login y Password Existente. \n"
                                        + "Tu fecha inicio no debe ser inferior a la  fecha de tu servidor");
                            }

                        } else {
                            JOptionPane.showMessageDialog(null, "Login y Password Existente ");
                        }

                        pencel = false;
                    }
                    //*************************************************************************************************

                    //********************************************SOLO LOGIN***********************************************
                    if (cons1 == false && cons2 == true) {

                        if (resultado > 0 && pass4.length() < 4) {
                            JOptionPane.showMessageDialog(null, "Login Existente, ademas la contraseña debe tener al menos 4 caracteres\n"
                                    + "y La fecha inicio no debe ser mayor  que la fecha fin");
                        } else if (pass4.length() < 4) {
                            JOptionPane.showMessageDialog(null, "Login Existente y la contraseña debe tener al menos 4 caracteres");
                        } else if (resultado2 < 0 && verfec == true) {

                            if (fecfin4.equals(fecini4)) {
                                JOptionPane.showMessageDialog(null, "Login Existente");
                                JOptionPane.showMessageDialog(null, "Y tu fecha inicio no debe ser inferior a la fecha de tu servidor");
                                JOptionPane.showMessageDialog(null, "Y tu fecha fin es incorrecta, ya que es lo mismo que tu fecha inicio");
                            } else if (resultado > 0) {//este if es nuevo
                                JOptionPane.showMessageDialog(null, "Login Existente");
                                JOptionPane.showMessageDialog(null, "Tu fecha inicio no debe ser inferior a la fecha de tu servidor");
                                JOptionPane.showMessageDialog(null, "Y la fecha inicio no debe ser mayor que la fecha fin");
                            } else {
                                JOptionPane.showMessageDialog(null, "Login Existente y tu fecha inicio no debe ser inferior a la fecha de tu servidor");
                            }
                        } else if (resultado > 0) {

                            JOptionPane.showMessageDialog(null, "Login Existente y La fecha inicio no debe ser mayor\n"
                                    + " que la fecha fin ");
                        } else {
                            JOptionPane.showMessageDialog(null, "Login Existente");
                        }

                        pencel = false;
                    }
                    //**************************************************************************************************

                    //****************************************SOLO PASSWORD********************************************
                    if (cons1 == true && cons2 == false) {

                        if (resultado2 < 0 && verfec == true) {

                            if (fecini4.equals(fecfin4)) {
                                JOptionPane.showMessageDialog(null, "Password Existente");
                                JOptionPane.showMessageDialog(null, "Tu fecha inicio no debe ser inferior a la fecha de tu servidor");
                                JOptionPane.showMessageDialog(null, "y tu fecha fin es incorrecta, ya que es lo mismo como tu fecha inicio");
                            } else if (resultado > 0) { //este if es nuevo
                                JOptionPane.showMessageDialog(null, "Password Existente");
                                JOptionPane.showMessageDialog(null, "Tu fecha inicio no debe ser inferior a la fecha de tu servidor");
                                JOptionPane.showMessageDialog(null, "y la fecha inicio no debe ser mayor que la fecha fin");
                            } else {
                                JOptionPane.showMessageDialog(null, "Password Existente y tu fecha inicio no debe ser inferior a la fecha de tu servidor");
                            }
                        } else if (resultado > 0) {
                            JOptionPane.showMessageDialog(null, "Password Existente y La fecha inicio no debe ser mayor \n"
                                    + "que la fecha fin");
                        } else {
                            JOptionPane.showMessageDialog(null, "Password Existente");
                        }
                        pencel = false;
                    }

                    if (pass4.length() < 4 && pencel == true) {
                        JOptionPane.showMessageDialog(null, "La contraseña  debe tener al menos 4 caracteres");
                        pencel = false;
                    }
                    //************************************************************************************************

                    //***********************************SOLO FECHAS***************************************************
                    if (resultado2 < 0 && verfec == true && pencel == true) {

                        //JOptionPane.showMessageDialog(null, " "+fec1);
                        //JOptionPane.showMessageDialog(null, " "+fec2);
                        if (fecini4.equals(fecfin4)) {
                            JOptionPane.showMessageDialog(null, "La fecha inicio no debe ser inferior que la fecha de tu servidor");
                            JOptionPane.showMessageDialog(null, "Tu fecha fin es incorrecto ya que es lo mismo que tu fecha inicio");
                        } else if (resultado > 0) {//este if es nuevo
                            JOptionPane.showMessageDialog(null, "La fecha inicio no debe ser inferior que la fecha de tu servidor");
                            JOptionPane.showMessageDialog(null, "Y la fecha inicio no debe ser mayor que la fecha fin");
                        } else {
                            JOptionPane.showMessageDialog(null, "La fecha inicio no debe ser inferior que la fecha de tu servidor");
                        }
                        pencel = false;
                    }

                    if (resultado > 0 && pencel == true) {
                        JOptionPane.showMessageDialog(null, "La fecha inicio no debe ser mayor que la fecha fin");
                        pencel = false;
                    }
                    //******************************************************************************************************

                    /*if(fecha.equals(fec1)){
                        JOptionPane.showMessageDialog(null, "La fecha inicio no debe ser igual a la fecha de tu servidor");
                        pencel = false;
                    }*/
                    Object estCta = manten.txtcuenta.getText();
                    String estCta2 = "" + estCta;

                    //JOptionPane.showMessageDialog(null, "numero de cuenta: "+estCta2);
                    if (pencel == true && resultado < 0 || pencel == true && fecini4.equals(fecfin4)) {
                        modelo.setValueAt(nombreseleccionada2, filaSeleccionada, 1);
                        modelo.setValueAt(login3, filaSeleccionada, 2);
                        modelo.setValueAt(fecini3, filaSeleccionada, 3); //iria Object fecini5
                        modelo.setValueAt(fecfin3, filaSeleccionada, 4);
                        modelo.setValueAt(estCta, filaSeleccionada, 5);
                        manten.table.setModel(modelo);

                        String[] parte = nombreseleccionada2.split(" ");
                        String name = parte[0];
                        String ape1 = parte[1];

                        PreparedStatement ps6 = null;
                        ResultSet rs6 = null;

                        String nCvperson = "SELECT DISTINCT mybdcomp4x00.mDtPerson.CvPerson AS \"CvPerson\"\n"
                                + "FROM mybdcomp4x00.mDtPerson\n"
                                + "JOIN mybdcomp4x00.cNombre ON mybdcomp4x00.mDtPerson.CvNombre = mybdcomp4x00.cNombre.CvNombre\n"
                                + "JOIN mybdcomp4x00.cApellido ON mybdcomp4x00.mDtPerson.CvApePat = mybdcomp4x00.cApellido.CvApellido\n"
                                + "WHERE mybdcomp4x00.cnombre.DsNombre = ?\n"
                                + "AND mybdcomp4x00.capellido.DsApellido = ?\n"
                                + "ORDER BY CvPerson DESC\n"
                                + "LIMIT 1";
                        ps6 = cn.prepareStatement(nCvperson);
                        ps6.setString(1, name);
                        ps6.setString(2, ape1);
                        rs6 = ps6.executeQuery();

                        String cvpersona = "";
                        if (rs6.next()) {
                            cvpersona = rs6.getString("CvPerson");
                        }

                        String actua = "UPDATE musuario SET CvPerson=?,LogUser=?,PassUser=?,fecini=?,fecFin=?,EdoCta=? WHERE CvUser=?";
                        ps = cn.prepareStatement(actua);
                        ps.setString(1, cvpersona);
                        ps.setString(2, login4);
                        ps.setString(3, pass4);
                        ps.setString(4, fecini4); //iria fecha
                        ps.setString(5, fecfin4);
                        ps.setString(6, estCta2);
                        ps.setString(7, cvuser2);
                        ps.executeUpdate();

                        JOptionPane.showMessageDialog(null, "Actualizacion Exitosa");
                    }

                    manten.txtlogin.setText("");
                    manten.txtPassword.setText("");
                    manten.comboname.setSelectedIndex(0);
                    manten.comboname.setEnabled(false);

                    boolean red = true;
                    do {
                        manten.txtfeinicio.setText(fecha);
                        red = false;
                    } while (red == true);

                    boolean blue = true;
                    do {
                        LocalDate fechini = LocalDate.parse(fecha);
                        LocalDate fecfinn = fechini.plusDays(10);
                        String fectermino = "" + fecfinn;
                        manten.txtfeterm.setText(fectermino);
                        blue = false;
                    } while (blue == true);
                    manten.txtcuenta.setText("1");

                } catch (Exception ex) {
                    System.out.println(ex);
                }
            }

        }

        //CONFIGURACION DEL BOTON CANCELAR EN (MANTENIMIENTO DE USUARIO)////////////////////////////////////////////////////////////
        if (e.getSource() == manten.botonCancel) {
            manten.comboname.setEnabled(false);
            manten.comboname.setSelectedIndex(0);
            manten.botonNuevo.setText("Nuevo");
            manten.txtlogin.setText("");
            manten.txtPassword.setText("");
            manten.setVisible(true);
            manten.setLocationRelativeTo(null);
            menup.dispose();
            boolean red = true;
            do {
                manten.txtfeinicio.setText(fecha);
                red = false;
            } while (red == true);

            manten.txtcuenta.setText("1");

            boolean blue = true;
            do {
                LocalDate fechini = LocalDate.parse(fecha);
                LocalDate fecfin = fechini.plusDays(10);
                String fectermino = "" + fecfin;
                manten.txtfeterm.setText(fectermino);
                blue = false;
            } while (blue == true);

            manten.botonModif.setText("Modifi");
            manten.botonModif.setBackground(Color.WHITE);
        }

        //CONFIGURACION DEL BOTON CONSULTAR EN (MANTENIMIENTO DE USUARIO)////////////////////////////////////////////////////
        if (e.getSource() == manten.botonConsul) {
            PreparedStatement ps = null;
            PreparedStatement ps2 = null;
            PreparedStatement ps3 = null;
            ResultSet rs = null;
            ResultSet rs2 = null;
            ResultSet rs3 = null;

            //DefaultTableModel modelo = new DefaultTableModel();
            manten.table.setModel(modelo);

            String sql1 = "SELECT DISTINCT\n"
                    + "	CONCAT(mybdcomp4x00.musuario.CvUser) AS \"CvUser\",\n"
                    + "    CONCAT(mybdcomp4x00.cNombre.DsNombre, ' ', mybdcomp4x00.Pater.DsApellido, ' ', mybdcomp4x00.Mater.DsApellido, ' (', mybdcomp4x00.ctpperson.DsTpPerson, ')') AS \"Nombre\",\n"
                    + "     CONCAT(mybdcomp4x00.musuario.LogUser ) AS\"Login\",\n"
                    + "     CONCAT(mybdcomp4x00.musuario.FecIni) AS \"FecIni\",\n"
                    + "    CONCAT(mybdcomp4x00.musuario.FecFin ) AS \"FecFin\",\n"
                    + "    CONCAT(mybdcomp4x00.musuario.EdoCta) AS \"EdoCta\"	\n"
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
                    + "    mybdcomp4x00.musuario ON mybdcomp4x00.mdtperson.CvPerson=mybdcomp4x00.musuario.CvPerson ORDER BY CvUser ASC";

            try {
                ps = cn.prepareStatement(sql1);
                rs = ps.executeQuery();
                //

                ResultSetMetaData md = rs.getMetaData();
                int canti_col = md.getColumnCount();

                //JOptionPane.showMessageDialog(null, " " + canti_col);
                modelo.addColumn("CvUser");
                modelo.addColumn("Nombre");
                modelo.addColumn("Login");
                modelo.addColumn("FecIni");
                modelo.addColumn("FecTer");
                modelo.addColumn("EdoCta");

                //JOptionPane.showMessageDialog(null, "Paso3 ");
                while (rs.next()) {
                    Object[] filas = new Object[canti_col];
                    for (int i = 0; i < canti_col; i++) {
                        filas[i] = rs.getObject(i + 1);
                    }
                    modelo.addRow(filas);
                }

            } catch (Exception ex) {
                System.out.println(ex);
            }
        }

        //CONFIGURACION DEL BOTON BORRAR EN (MANTENIMIENTO DE USUARIO)/////////////////////////////////////////////////////
        if (e.getSource() == manten.botonBorrar) {
            //DefaultTableModel modelo = new DefaultTableModel();
            //manten.table.setModel(modelo);
            PreparedStatement ps = null;
            PreparedStatement ps2 = null;
            PreparedStatement ps3 = null;
            PreparedStatement ps4 = null;
            ResultSet rs = null;
            ResultSet rs2 = null;
            ResultSet rs3 = null;
            ResultSet rs4 = null;

            int filamarcada = manten.table.getSelectedRow();
            DefaultTableModel model = (DefaultTableModel) manten.table.getModel();

            int fila = filamarcada + 1;
            int cvuser2 = 0;
            try {
                String cvuser = "SELECT CvUser from macceso WHERE CvUser=?";
                ps4 = cn.prepareStatement(cvuser);
                ps4.setInt(1, fila);
                rs4 = ps4.executeQuery();

                if (rs4.next()) {
                    cvuser2 = Integer.parseInt(rs4.getString("CvUser"));
                    //JOptionPane.showMessageDialog(null, " "+cvuser2);
                }

            } catch (Exception ex) {
                System.out.println(ex);
            }

            if (filamarcada == -1) {
                JOptionPane.showMessageDialog(null, "Selecciona una fila");
            } else if (fila == cvuser2) {
                JOptionPane.showMessageDialog(null, "No se puede eliminar, ya que completa informacion");
            } else {

                int opcion = JOptionPane.showConfirmDialog(null, "¿Seguro quieres eliminar tales datos?", "Confirmación", JOptionPane.YES_NO_OPTION);

                // Verificar la opción seleccionada por el usuario
                if (opcion == JOptionPane.YES_OPTION) {
                    Object cvuser = model.getValueAt(filamarcada, 0);
                    //JOptionPane.showMessageDialog(null, " "+cvuser);
                    model.removeRow(filamarcada);

                    String eliminafila = "DELETE FROM musuario WHERE CvUser=?";
                    try {
                        ps = cn.prepareStatement(eliminafila);
                        ps.setObject(1, cvuser);
                        int filaE = ps.executeUpdate();

                        if (filaE > 0) {
                            JOptionPane.showMessageDialog(null, "Datos eliminados");
                        } else {
                            JOptionPane.showMessageDialog(null, "No se encontro la cvuser de la BD");
                        }
                    } catch (Exception ex) {
                        System.out.println(ex);
                    }
                } else {
                    System.out.println();
                }
            }

        }

        //------------------------------------FIN DE LA CONFIGURACION DEL MANTENIMIENTO DE USUARIO-------------------------------
    }

}
