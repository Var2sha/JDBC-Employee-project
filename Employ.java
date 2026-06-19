package libraries.Java2;
 import java.sql.*;
public class Employ {

    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/mits";
        String user="root";
        String password="varsha@123";
        try(Connection conn1= DriverManager.getConnection(url,user,password)){
            System.out.println("Database connected successfully");
            Statement stmt=conn1.createStatement();
            stmt.executeUpdate("CREATE TABLE Employ(eid INT PRIMARY KEY, ename VARCHAR(10),ejobrole VARCHAR(10),ehiredate DATE,esalary INT)");
            System.out.println("table successfully created");
        }catch(SQLException e){
            e.printStackTrace();
        }
}
}

