import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // Student saved in database
    public void addStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students (id, name, email, roll_no) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            ps.setInt(4, s.getRollNo());
            ps.executeUpdate();

            con.close();
            System.out.println("Saved: " + s.getName());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // see and read all student from database
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                int rollNo = rs.getInt("roll_no");
                list.add(new Student(id, name, email, rollNo));
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    // update student details
    public void updateStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE students SET name = ?, email = ?, roll_no = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getRollNo());
            ps.setInt(4, s.getId());
            int rows = ps.executeUpdate();

            con.close();
            if (rows > 0) {
                System.out.println("Updated: " + s.getName());
            } else {
                System.out.println("No student found with id " + s.getId());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Delete Student from using id 
    public void deleteStudent(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            con.close();
            if (rows > 0) {
                System.out.println("Deleted student with id " + id);
            } else {
                System.out.println("No student found with id " + id);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}