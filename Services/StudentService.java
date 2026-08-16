package Services;
import Entity.Student;
import Repository.StudentRepository;
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService() {
        this.studentRepository = new StudentRepository();
    }
    public void deleteStudentService(int Student_id) {
        if(Student_id < 0){
            return ;
        }
        studentRepository.deleteStudentRepo(Student_id);
    }
    public boolean saveStudentService(int Student_id, String Name, String Course){
        if (Student_id <= 0 || Name == null || Name.trim().isEmpty() || Course == null || Course.trim().isEmpty()) {
            System.out.println("Validation failed: Student ID, name and course are required.");
            return false;
        }

        Student studentData = new Student(Student_id, Name.trim(), Course.trim());
        return studentRepository.saveStudent(studentData);
    }
    public void updateStudentService(int Student_id, Student updatedStudentData){
       if (Student_id <= 0 || updatedStudentData == null) {
        return ;
       }
       if (updatedStudentData.getName() == null || updatedStudentData.getCourse() == null ||
           updatedStudentData.getName().trim().isEmpty() || updatedStudentData.getCourse().trim().isEmpty()) {
        return ;
       }
       studentRepository.updateStudentRepo(Student_id, updatedStudentData);
    }
    public void getAllStudentsService(){
        studentRepository.getAllStudentsRepo();
    }
}
