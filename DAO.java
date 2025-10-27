
import java.sql.*;

public class DAO {
    public static void main(String[] args) throws Exception {
        EmployeeDAO dao = new EmployeeDAO();
        Employee e1 = dao.getEmployee(1);
        System.out.println(e1.name);
    }
}

class EmployeeDAO {
    public Employee getEmployee(int id) {
        try {
            String query = "select name from employee where id=" + id;
            Employee e = new Employee();
            e.id = id;
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sample", "root", "");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            rs.next();

            String name1 = rs.getString(1);
            e.name = name1;
            return e;

        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }
}

class Employee {
    int id;
    String name;
}
