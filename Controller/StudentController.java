package Controller;
import Services.StudentService;
public class StudentController {
    public final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public void deleteStudentController(int Student_id) {
        studentService.deleteStudentService(Student_id);
    }
    public boolean saveStudentController(int Student_id, String Name, String Course){
        return studentService.saveStudentService(Student_id, Name, Course);
    }
    public void updateStudentController(int Student_id, String Name, String Course){
        studentService.updateStudentService(Student_id, new Entity.Student(Student_id, Name, Course));
    }
    public void getAllStudentsController(){
        studentService.getAllStudentsService();
    }
    

    

  

}
