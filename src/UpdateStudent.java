import java.sql.*;

 class UpdateStudent {

    public void updateStudent() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentmanagement",
                "root",
                "Aa1@1234");

        Statement st = con.createStatement();

        String query =
                "UPDATE student SET sadd='Mumbai' WHERE sno=103";

        int rows = st.executeUpdate(query);

        System.out.println(rows + " Row Updated");

        st.close();
        con.close();

    }
}
