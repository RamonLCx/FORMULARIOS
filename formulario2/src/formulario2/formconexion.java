package formulario2;

import java.sql.*;
import javax.swing.JOptionPane;
/**
 * @author leyva gastelum
 */
public class formconexion {
    

    static String url="jdbc:mysql://localhost:3306/formulario2";
    static String user = "root";
    static String pass= "";
    
    public static Connection conectar() {
        Connection con=null;
        try{
                con = DriverManager.getConnection(url,user,pass);
                JOptionPane.showMessageDialog(null,"CONEXION REALIZADA");
                
        }
        catch(SQLException e)
        {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "ERROR!!");
        }
        return con;
    }
    
}
