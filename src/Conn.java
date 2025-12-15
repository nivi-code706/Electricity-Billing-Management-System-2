package electricity.billing.system;

import java.sql.*;

public class Conn {

    Connection c;
    Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // ensures driver is loaded
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/ebs", "root", "Root@1234");

            // ✅ Ensure changes (INSERT/UPDATE) are committed immediately
            c.setAutoCommit(true);

            s = c.createStatement();
            System.out.println("✅ Connected to MySQL Database: ebs");
        } catch (Exception e) {
            System.out.println("❌ Database Connection Failed!");
            e.printStackTrace();
        }
    }
}
