package employee.managment.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Coon {

    Connection connection;
    Statement statement;

    public Coon(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeemanagment","root","21062106");
            statement =connection.createStatement();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
