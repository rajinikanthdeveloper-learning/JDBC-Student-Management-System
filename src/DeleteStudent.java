import java.sql.*;

 class DeleteStudent {

    public  void deleteStudent() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentmanagement",
                "root",
                "Aa1@1234");

        Statement st = con.createStatement();

        String query =
                "DELETE FROM student WHERE sno=107";

        int rows = st.executeUpdate(query);

        System.out.println(rows + " Row Deleted");

        st.close();
        con.close();

    }
}
