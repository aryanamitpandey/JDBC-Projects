package Entity;

public class Student {
    private int Student_id;
    private String Name;
    private String Course;

    public Student(int student_id, String name, String course) {
        Student_id = student_id;
        Name = name;
        Course = course;
    }


    public int getStudent_id() {
        return Student_id;
    }
    public void setStudent_id(int student_id) {
        Student_id = student_id;
    }
    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }
    public String getCourse() {
        return Course;
    }
    public void setCourse(String course) {
        Course = course;
    }
  
  
    
}
