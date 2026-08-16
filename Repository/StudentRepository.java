package Repository;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;


import Entity.Student;

public class StudentRepository {
    private final static String DB_URL = "jdbc:mysql://localhost:3306/ducatdb";
    private final static String USER = "root";
    private final static String PASSWORD = "root";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASSWORD);
    }

    public void updateStudentRepo(int student_id, Student updatedStudentData) {
        try (
                Connection connection = getConnection();
                Statement statement = connection.createStatement();) {

            String query = "update student set Name = '" + updatedStudentData.getName() + "', Course = '"
                    + updatedStudentData.getCourse() + "' where Student_id = " + student_id;
            int rowUpdated = statement.executeUpdate(query);
            if (rowUpdated > 0) {
                System.out.println("Student data updated successfully.");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudentRepo(int student_id) {
        try (
                Connection connection = getConnection();
                Statement statement = connection.createStatement();
            ){
            String query = "delete from student where Student_id = " + student_id;
            int rowUpdated = statement.executeUpdate(query);

            if (rowUpdated > 0) {
                System.out.println("Student data deleted successfully.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void getAllStudentsRepo() {
        try (
                Connection connection = getConnection();
                Statement statement = connection.createStatement();
            ){
            String query = "select * from student";
            ResultSet rs = statement.executeQuery(query);

            while (rs.next()) {
                int studentId = rs.getInt("Student_id");
                String name = rs.getString("Name");
                String course = rs.getString("Course");
                System.out.println("Student ID: " + studentId + ", Name: " + name + ", Course: " + course);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public boolean saveStudent(Student studentData){
        try(
            Connection connection = getConnection();
            Statement statement = connection.createStatement();
        ){
            String query = "insert into student (Student_id, Name, Course) values (" + studentData.getStudent_id() + ", '" + studentData.getName() + "', '" + studentData.getCourse() + "')";
            int rowInserted = statement.executeUpdate(query);

            if(rowInserted > 0) {
            
                return true;
            } else {
                System.out.println("Failed to save student data.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}