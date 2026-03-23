package epek_international_mis;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author DE LL
 */
public class databaseDetails {

    public databaseDetails() {
    }
    static boolean flag=false;
    public static Connection conDB() {
        try {
            String db_name = "epekmis";
            String user = "root";
            String password = "";

            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection
        ("jdbc:mysql://localhost:3306/" + db_name + 
                "?useUnicode=true&characterEncoding=UTF-8", user, password);
            flag=true;
            //System.out.println("Connection built!");
            return con;
        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println("Database details: Error in database connection! ");

            //System.err.println("Database details: Error in database connection! " + ex.getMessage());
            return null;
        }
    }

}
