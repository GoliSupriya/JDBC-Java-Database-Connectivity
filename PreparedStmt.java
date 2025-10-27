import java.sql.*;

public class PreparedStmt {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/sample";
        String uname = "root";
        String pass = "";
        String name = "Suneo";
        int age = 24;
        double gpa = 7.5;

        String query1 = "INSERT INTO jdbcpractice VALUES (?,?,?)";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(url, uname, pass);
        PreparedStatement st = con.prepareStatement(query1);
        st.setString(1, name);
        st.setInt(2, age);
        st.setDouble(3, gpa);
        int count = st.executeUpdate();

        System.out.println(count + " row/s effected");
        con.close();
        st.close();
    }
}
