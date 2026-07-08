import java.sql.*;
 class SelectStudent {

    public  void selectStudent()throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentmanagement",
                "root",
                "Aa1@1234");

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM student");

        while(rs.next()) {

            System.out.println(
                    rs.getInt("sno") + " "
                            + rs.getString("sname") + " "
                            + rs.getString("sadd"));

        }

        rs.close();
        st.close();
        con.close();

    }
}
