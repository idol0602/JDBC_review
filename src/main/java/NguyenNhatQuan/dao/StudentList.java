package NguyenNhatQuan.dao;

import NguyenNhatQuan.model.Student;
import NguyenNhatQuan.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentList {
    private Connection connection;

    public StudentList() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Student> getAll() {
     List<Student> list = new ArrayList<>();

     String sql = "SELECT * FROM students ORDER BY id";
     try(Statement stmt = connection.createStatement();
     ) {
         ResultSet rs = stmt.executeQuery(sql);
        while(rs.next()) {
            Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getInt("age"),
                    rs.getDouble("gpa")
            );
            list.add(student);
        }
     } catch (Exception e) {
         throw new RuntimeException(e);
     }
     return list;
    }

    public boolean add(Student student) {
        String sql = "INSERT INTO students (name,email,age,gpa) VALUES (?,?,?,?)";
        try(PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1,student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setInt(3, student.getAge());
            pstmt.setDouble(4, student.getGpa());

            int rows = pstmt.executeUpdate();
            if(rows > 0) {
                return true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public boolean update(Student student) {
        String sql = "UPDATE students SET name=?, email=?, age=?, gpa=? WHERE id=?";
        try(PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setInt(3, student.getAge());
            pstmt.setDouble(4, student.getGpa());
            pstmt.setInt(5, student.getId());

            int rows = pstmt.executeUpdate();
            if(rows > 0) {
                return true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if(rows > 0) {
                return true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public Student findById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(sql);
        ) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getDouble("gpa")
                );
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
