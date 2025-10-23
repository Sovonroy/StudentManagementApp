package DataAccessObject;

import connectionProvider.CP;
import entity.Student;
import java.sql.*;

/**
 * Data Access Object for Student operations
 * @author Sovon Roy
 */
public class StudentDAO {

    // ✅ INSERT STUDENT
    public static boolean insertStudentToDB(Student student) {
        boolean status = false;
        Connection con = null;
        PreparedStatement pstmt = null;
        
        try {
            con = CP.getConnection();
            if (con == null) {
                System.out.println("❌ Database connection failed!");
                return false;
            }

            ensureTableExists(con);

            String insertQuery = "INSERT INTO student(sName, sNumber, sCity) VALUES (?, ?, ?)";
            pstmt = con.prepareStatement(insertQuery);
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getNumber());
            pstmt.setString(3, student.getCity());

            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                status = true;
                System.out.println("✅ Student inserted successfully!");
            } else {
                System.out.println("❌ No rows affected during insertion!");
            }

        } catch (Exception e) {
            System.out.println("❌ Error in insertStudentToDB: " + e.getMessage());
        } finally {
            closeResources(pstmt, con);
        }
        return status;
    }
    
    // ✅ UPDATE STUDENT
    public static boolean updateStudent(int sid, int option, String val) {
        boolean status = false;
        Connection con = null;
        PreparedStatement pstmt = null;
        
        try {
            con = CP.getConnection();
            if (con == null) {
                System.out.println("❌ Database connection failed!");
                return false;
            }

            String updateQuery = "";
            String fieldName = "";
            
            if (option == 1) {
                updateQuery = "UPDATE student SET sName = ? WHERE sid = ?";
                fieldName = "Name";
            } else if (option == 2) {
                updateQuery = "UPDATE student SET sNumber = ? WHERE sid = ?";
                fieldName = "Phone Number";
            } else if (option == 3) {
                updateQuery = "UPDATE student SET sCity = ? WHERE sid = ?";
                fieldName = "City";
            } else {
                System.out.println("❌ Invalid option!");
                return false;
            }

            pstmt = con.prepareStatement(updateQuery);
            pstmt.setString(1, val);
            pstmt.setInt(2, sid);

            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                status = true;
                System.out.println("✅ " + fieldName + " updated successfully!");
            } else {
                System.out.println("❌ No student found with ID: " + sid);
            }

        } catch (Exception e) {
            System.out.println("❌ Error in updateStudent: " + e.getMessage());
        } finally {
            closeResources(pstmt, con);
        }
        return status;
    }
    
    // ✅ DELETE STUDENT
    public static boolean deleteStudent(int sid) {
        boolean status = false;
        Connection con = null;
        PreparedStatement pstmt = null;
        
        try {
            con = CP.getConnection();
            if (con == null) {
                System.out.println("❌ Database connection failed!");
                return false;
            }

            String deleteQuery = "DELETE FROM student WHERE sid = ?";
            pstmt = con.prepareStatement(deleteQuery);
            pstmt.setInt(1, sid);

            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                status = true;
                System.out.println("✅ Student deleted successfully!");
            } else {
                System.out.println("❌ No student found with ID: " + sid);
            }

        } catch (Exception e) {
            System.out.println("❌ Error in deleteStudent: " + e.getMessage());
        } finally {
            closeResources(pstmt, con);
        }
        return status;
    }
    
    // ✅ DISPLAY ALL STUDENTS
    public static void displayStudent() {
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            con = CP.getConnection();
            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM student");
            
            System.out.println("\n📊 === ALL STUDENTS ===");
            System.out.println("+-----+------------------+-------------+-----------+");
            System.out.println("| ID  | Name             | Phone       | City      |");
            System.out.println("+-----+------------------+-------------+-----------+");
            
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                int id = rs.getInt("sid");
                String name = rs.getString("sName");
                String number = rs.getString("sNumber");
                String city = rs.getString("sCity");
                
                System.out.printf("| %-3d | %-16s | %-11s | %-9s |\n", id, name, number, city);
            }
            
            if (!hasData) {
                System.out.println("|           No students found!           |");
            }
            System.out.println("+-----+------------------+-------------+-----------+");
            
        } catch (Exception e) {
            System.out.println("❌ Error displaying students: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // ✅ GET STUDENT BY ID (for verification)
    public static Student getStudentById(int sid) {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Student student = null;
        
        try {
            con = CP.getConnection();
            String query = "SELECT * FROM student WHERE sid = ?";
            pstmt = con.prepareStatement(query);
            pstmt.setInt(1, sid);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                student = new Student(
                    rs.getInt("sid"),
                    rs.getString("sName"),
                    rs.getString("sNumber"),
                    rs.getString("sCity")
                );
            }
        } catch (Exception e) {
            System.out.println("❌ Error getting student by ID: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return student;
    }
    
    public static void initializeDatabase() {
        Connection con = null;
        try {
            con = CP.getConnection();
            if (con == null) {
                System.out.println("❌ Database connection failed during initialization!");
                return;
            }
            
            ensureTableExists(con);
            
        } catch (Exception e) {
            System.out.println("❌ Database initialization failed: " + e.getMessage());
        } finally {
            closeResources(null, con);
        }
    }
    
    private static void ensureTableExists(Connection con) {
        Statement stmt = null;
        try {
            stmt = con.createStatement();
            
            String createTableSQL = "CREATE TABLE IF NOT EXISTS student (" +
                    "sid INT AUTO_INCREMENT PRIMARY KEY, " +
                    "sName VARCHAR(200) NOT NULL, " +
                    "sNumber VARCHAR(20) NOT NULL, " +
                    "sCity VARCHAR(100) NOT NULL" +
                    ")";
            
            stmt.executeUpdate(createTableSQL);
            
        } catch (Exception e) {
            System.out.println("❌ Error ensuring table exists: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    private static void closeResources(PreparedStatement pstmt, Connection con) {
        try {
            if (pstmt != null) pstmt.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}