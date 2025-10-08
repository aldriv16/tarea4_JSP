/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Aldriv
 */
public class Estudiantes {
    
    private String carne,nombres,apellidos,direccion,telefono,fecha_nacimiento,correo_electronico;
    private int id_estudiante,id_tipo_sangre;
    Conexion cn;
    
    public Estudiantes (){}
    
    public Estudiantes (int id_estudiante, String carne, String nombres, String apellidos, String direccion,String telefono, String correo_electronico, int id_tipo_sangre, String fecha_nacimiento){
        //super(carne,nombres,apellidos,direccion,telefono,correo,fecha_nacimiento);
        
        this.id_estudiante = id_estudiante;
        this.id_tipo_sangre = id_tipo_sangre;
        this.carne = carne;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo_electronico = correo_electronico;
        this.fecha_nacimiento = fecha_nacimiento;
        
        
    }

    
     
    
    public String getCarne() {
        return carne;
    }

    public void setCarne(String carne) {
        this.carne = carne;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(String fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }   

    public int getId_estudiante() {
        return id_estudiante;
    }

    public void setId_estudiante(int id_estudiante) {
        this.id_estudiante = id_estudiante;
    }

    public int getId_tipo_sangre() {
        return id_tipo_sangre;
    }

    public void setId_tipo_sangre(int id_tipo_sangre) {
        this.id_tipo_sangre = id_tipo_sangre;
    }

    public String getCorreo_electronico() {
        return correo_electronico;
    }

    public void setCorreo_electronico(String correo_electronico) {
        this.correo_electronico = correo_electronico;
    }
  

    public DefaultTableModel leer(){
  DefaultTableModel tabla = new DefaultTableModel();
  try{
      cn = new Conexion();
      cn.abrir_conexion();
      String query = "select e.id_estudiante as id,e.carne,e.nombres,e.apellidos,e.direccion,e.telefono,e.correo_electronico,t.sangre,e.fecha_nacimiento from estudiantes as e inner join tipos_sangre as t on e.id_tipo_sangre = t.id_tipo_sangre;";
      ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
      String encabezado[] = {"id_estudiante","carne","nombres","apellidos","direccion","telefono","correo_electronico","id_tipo_sangre","fecha_nacimiento"};
      tabla.setColumnIdentifiers(encabezado);
      String datos[] = new String[9];
      while(consulta.next()){
          datos[0] = consulta.getString("id");
          datos[1] = consulta.getString("carne");
          datos[2] = consulta.getString("nombres");
          datos[3] = consulta.getString("apellidos");
          datos[4] = consulta.getString("direccion");
          datos[5] = consulta.getString("telefono");
          datos[6] = consulta.getString("correo_electronico");
          datos[7] = consulta.getString("sangre");
          datos[8] = consulta.getString("fecha_nacimiento");
          tabla.addRow(datos);
      }
      cn.cerrar_conexion();
  }catch(SQLException ex){
  System.out.println("Error: " + ex.getMessage());
  }
  return tabla;
  }  
 
 public int crear(){
      int retorno = 0; // 1
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "INSERT INTO estudiantes(id_estudiante,carne,nombres,apellidos,direccion,telefono,correo_electronico,id_tipo_sangre,fecha_nacimiento) VALUES(?,?,?,?,?,?,?,?,?);";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getCarne());
          parametro.setString(2, getNombres());
          parametro.setString(3, getApellidos());
          parametro.setString(4, getDireccion());
          parametro.setString(5, getTelefono());
          parametro.setString(6, getCorreo_electronico());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setInt(8, getId_tipo_sangre());
          retorno = parametro.executeUpdate(); // 2
          System.out.println("Se inserto " + Integer.toString(retorno)  + " Registo"); //3
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
      return retorno; // 4
  }
 
 
 public int actualizar(){
      int retorno = 0;
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "UPDATE estudiantes SET id_estudiante=? , carne=? , nombres=? , apellidos=? , direccion=? ,telefono=? , correo_electronico=? ,id_tipo_sangre=? ,fecha_nacimiento=? WHERE id_estudiante=?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getCarne());
          parametro.setString(2, getNombres());
          parametro.setString(3, getApellidos());
          parametro.setString(4, getDireccion());
          parametro.setString(5, getTelefono());
          parametro.setString(6, getFecha_nacimiento());
          parametro.setString(7, getCorreo_electronico());
          parametro.setInt(8, getId_tipo_sangre());          
          retorno = parametro.executeUpdate();
          System.out.println("Se actualizo " + Integer.toString(retorno)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
      return retorno;
  }
 
 public int borrar(){
      int retorno = 0;
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "delete from estudiantes where id_estudiante = ?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setInt(1, getId_tipo_sangre());
          retorno = parametro.executeUpdate();
          System.out.println("Se elimino " + Integer.toString(retorno)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
      return retorno;
  }

    
}
