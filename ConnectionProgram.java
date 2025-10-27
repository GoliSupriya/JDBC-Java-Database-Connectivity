import java.sql.*;

public class ConnectionProgram {
	public static void main(String[] args) throws Exception {
		String url = "jdbc:mysql://localhost:3306/sample";
		String uname = "root";
		String pass = "";
		String query = "select name from jdbcpractice where age=30";

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection(url, uname, pass);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);

		rs.next();

		String name = rs.getString("name");
		System.out.println(name);

		con.close();
		st.close();
		rs.close();
	}
}
