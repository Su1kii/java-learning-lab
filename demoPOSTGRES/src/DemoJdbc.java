import java.sql.*;

public class DemoJdbc {
    public static void main(String[] args) throws Exception {

        /*
            import package
            load and register
            create connection
            execute statement
            process the results
            close
         */

        String url = "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "May9596413@";
        String sql = "insert into student values (4, 'John', 48)";

//      Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        System.out.println("Connected to database successfully");
        Statement st = con.createStatement();
        boolean status = st.execute(sql);

//        ResultSet rs = st.executeQuery(sql);
//        rs.next();
//        String name = rs.getString("sname");
//        System.out.println("Name of student is " + name);

//        while (rs.next()) {
//            System.out.print(rs.getInt(1) + " - ");
//            System.out.print(rs.getString(2) + " - ");
//            System.out.println(rs.getInt(3));
//        }

        con.close();
        System.out.println("Connection closed successfully");

    }
}
