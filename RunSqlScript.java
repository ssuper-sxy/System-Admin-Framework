import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RunSqlScript {

    private static final String URL = "jdbc:mysql://192.168.0.234:3306/";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "1234567";
    private static final String SQL_SCRIPT_PATH = "d:\\work\\forOthers\\model\\SHFG-Framework\\docs\\sql\\init.sql";

    public static void main(String[] args) {
        Connection conn = null;
        Statement stmt = null;

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");

            // Connect to MySQL server (without specifying database first)
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            stmt = conn.createStatement();
            
            // Read SQL file
            List<String> sqlCommands = readSqlFile(SQL_SCRIPT_PATH);
            
            // Execute SQL commands
            for (String sql : sqlCommands) {
                if (!sql.trim().isEmpty() && !sql.trim().startsWith("--")) {
                    System.out.println("Executing: " + sql);
                    stmt.executeUpdate(sql);
                    System.out.println("Execution successful");
                }
            }
            
            System.out.println("SQL script execution completed!");
            
        } catch (Exception e) {
            System.err.println("Failed to execute SQL script: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static List<String> readSqlFile(String filePath) throws Exception {
        List<String> sqlCommands = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                // Ignore comment lines
                if (line.startsWith("--")) {
                    continue;
                }
                
                sql.append(line);
                
                // SQL command ends with semicolon
                if (line.endsWith(";")) {
                    sqlCommands.add(sql.toString());
                    sql = new StringBuilder();
                } else if (!line.isEmpty()) {
                    sql.append("\n");
                }
            }
            
            // Handle last command that might not have semicolon
            if (sql.length() > 0 && !sql.toString().trim().isEmpty()) {
                sqlCommands.add(sql.toString());
            }
        }
        
        return sqlCommands;
    }
}