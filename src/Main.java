import java.sql.Connection;
import java.sql.DriverManager;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentmanagement";
        String username = "root";
        String password = "Aa1@1234";

        try {
            // Load MySQL JDBC Driver (optional for Connector/J 8.x and later,
            // but good for beginners)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, username, password);


            System.out.println(" MySQL Database Connected Successfully ");
            System.out.println("=================================");


            System.out.println("Connection Object : " + con);


            InsertStudent insert = new InsertStudent();
            SelectStudent select = new SelectStudent();
            UpdateStudent update = new UpdateStudent();
            DeleteStudent delete = new DeleteStudent();

            System.out.println("\n========== DELETE ==========");
            delete.deleteStudent();

            System.out.println("========== INSERT ==========");
            insert.insertStudent();

            System.out.println("\n========== SELECT ==========");
            select.selectStudent();

            System.out.println("\n========== UPDATE ==========");
            update.updateStudent();

            System.out.println("\n========== SELECT AFTER UPDATE ==========");
            select.selectStudent();



            System.out.println("\n========== SELECT AFTER DELETE ==========");
            select.selectStudent();



            // Close Connection
            con.close();

            System.out.println("Connection Closed Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}