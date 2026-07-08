import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

 class InsertStudent {

    public void insertStudent() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentmanagement",
                "root",
                "Aa1@1234");

        Statement st = con.createStatement();

        String query = "INSERT INTO student VALUES(107,'Kethan','Hyderabad')";

        int rows = st.executeUpdate(query);

        System.out.println(rows + " Row Inserted Successfully");

        st.close();
        con.close();
    }
}
