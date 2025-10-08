/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
/**
 *
 * @author Aldriv
 */
public class tipos_sangre {
    Conexion cn;   
    private String sangre;
    private int id_tipo_sangre;
    
    public tipos_sangre (){}
    
    public tipos_sangre(int id_tipo_sangre, String sangre){
    this.sangre = sangre;
    this.id_tipo_sangre = id_tipo_sangre;
    }

    public String getSangre() {
        return sangre;
    }

    public void setSangre(String sangre) {
        this.sangre = sangre;
    }

    public int getId_tipo_sangre() {
        return id_tipo_sangre;
    }

    public void setId_tipo_sangre(int id_tipo_sangre) {
        this.id_tipo_sangre = id_tipo_sangre;
    }
    
    
    public HashMap leer(){
     HashMap<String,String> drop  = new HashMap(); 
     try{
         cn  = new Conexion();
         cn.abrir_conexion();
         String query = "SELECT id_tipo_sangre,sangre FROM tipos_sangre;";
         ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
                
            while(consulta.next()){
                drop.put(consulta.getString("id_tipo_sangre"), consulta.getString("sangre"));
            }
         cn.cerrar_conexion();
     }catch(SQLException ex){
       System.out.println("Error: " + ex.getMessage());
     }
     return drop;
    }
}
     