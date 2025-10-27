import java.sql.*;

public class SelectAllRecords {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/sample";
        String uname = "root";
        String pass = "";
        String query = "select * from jdbcpractice";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(url, uname, pass);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            String name = rs.getString(1);
            int age = rs.getInt(2);
            Double gpa = rs.getDouble(3);

            System.out.println(name + " : " + age + " : " + gpa);
        }
        con.close();
        st.close();
        rs.close();
    }
}
