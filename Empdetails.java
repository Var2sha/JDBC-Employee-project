package libraries.Java2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
public class Empdetails {
    static String url = "jdbc:mysql://localhost:3306/mits";
    static String user = "root";
    static String password = "varsha@123";

    static  Scanner sc = new Scanner(System.in);
    static void addEmp(Connection conn){
        try{
            PreparedStatement ps = conn.prepareStatement(
            "Insert into employ values (?, ?, ?, ?, ?)"
        );
        System.out.print("id: ");
        ps.setInt(1, sc.nextInt());

    System.out.print("name: ");
    ps.setString(2, sc.next());

    System.out.print("role: ");
    ps.setString(3, sc.next());

    System.out.print("hiredate (yyyy-mm-dd): ");
    String dateInput = sc.next();

    java.sql.Date sqlDate = java.sql.Date.valueOf(dateInput);
    ps.setDate(4, sqlDate);

    System.out.print("empsalary: ");
    ps.setInt(5, sc.nextInt());

    ps.executeUpdate();
    System.out.println("Employee details added");
    }catch(Exception e){
        e.printStackTrace();
    }
}
    static void displayAll(Connection conn) {
    try {
        ResultSet rs = conn.createStatement().executeQuery("select*from employ");
         System.out.println("\neid - ename - eROLE - ehiredate - esalary");

        while (rs.next()) {
            System.out.println(
                rs.getInt("eid") + " - " +
                rs.getString("ename") + " - " +
                rs.getString("ejobrole") + " - " +
                rs.getDate("ehiredate") + " - " +
                rs.getInt("esalary")
            );
        }
    displayAll(conn);
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    static void updateSalary(Connection conn) {
        try {
            System.out.print("Enter id:");
            int id = sc.nextInt();

            System.out.print("enter salary");
            int sal = sc.nextInt();

            PreparedStatement ps = conn.prepareStatement(
                "update Employ SET esalary=? WHERE eid=?"
            );

            ps.setInt(1, sal);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Salary Updated!");
           // displayAll(conn);  
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static void deleteEmp(Connection conn) {
        try {
            System.out.print("enter id");
            int id = sc.nextInt();

            PreparedStatement ps = conn.prepareStatement(
                "delete from Employ where eid=?"
            );

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Emp deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static void displayCol(Connection conn) {
    try {

        System.out.println("Enter column name");
        String col = sc.next();
        ResultSet rs = conn.createStatement().executeQuery("SELECT " + col + " FROM Employ");
        while (rs.next()) {
            System.out.println(rs.getString(1));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public static void main(String[] args) {

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            while (true) {
                System.out.println("1. Addemployee"+"2. Displayall"+"3. Updatesalary"+"4. Deleteemployee"+"5.displaycol"+"6.exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                switch (ch) {
                    case 1 -> addEmp(conn);
                    case 2 -> displayAll(conn);
                    case 3 -> updateSalary(conn);
                    case 4 -> deleteEmp(conn);
                    case 5 -> displayCol(conn);
                    case 6 -> System.exit(0);
                    
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}