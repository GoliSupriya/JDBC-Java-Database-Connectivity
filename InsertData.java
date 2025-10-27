import java.sql.*;

public class InsertData {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/sample";
        String uname = "root";
        String pass = "";
        String name = "Nobitha";
        int age = 28;
        double gpa = 9.3;

        String query1 = "INSERT INTO jdbcpractice VALUES ('" + name + "', " + age + ", " + gpa + ")";
        // String query = "insert into jdbcpractice values('doreamon',31,8.4)";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(url, uname, pass);
        Statement st = con.createStatement();
        int count = st.executeUpdate(query1);

        System.out.println(count + " row/s effected");
        con.close();
        st.close();
    }
}
