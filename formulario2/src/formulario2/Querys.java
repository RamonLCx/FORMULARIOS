
package formulario2;

import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Leyva Gastelum
 */
public class Querys {
    
    int bandera = 0;
    
public int insertar(String nombre, String apellido_p, String apellido_m,int edad, String sexo,String fecha_nac,String telefono ,String correo,String direccion){
        formconexion dbc = new formconexion();
        Connection c;
        c=dbc.conectar();
        //BigInteger t = new BigInteger("1");
       // t = t.multiply(new BigInteger(tel));
        try{
            String query = "insert into usuarios4 (id_usuario, nombre,apellido_p,apellido_m,edad,sexo,fecha_nac,telefono,correo,direccion) values (default,?,?,?,?,?,?,?,?,?)";
            PreparedStatement p = c.prepareStatement(query);
            p.setString(1,nombre);
            p.setString(2,apellido_p);
            p.setString(3,apellido_m);
            p.setInt(4,edad);
            p.setString(5,sexo);
            p.setString(6,fecha_nac);
            p.setString(7,telefono);
            p.setString(8,correo);
            p.setString(9,direccion);
            p.execute();
            bandera=1;
           
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            if(c!= null){
                try{
                    c.close();
                    JOptionPane.showMessageDialog(null,"CONEXION FINALIZADA");
                }catch(SQLException e){
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null,"NO SE PUDO FINALIZAR LA CONEXION");
                }
            }
        }
        return bandera;
    }
}
