import java.util.HashMap;
import java.util.Map;
public class StudentManager implements StudentServices {
    private Map<Integer,Student> students = new HashMap<>();

    @Override 
    public void addStudent(Student student){
        if(students.containsKey(student.getId())){
            System.out.println("Student with id " + student.getId() + "already exists.");
        }else{
            students.put(student.getId(),student);
            System.out.println("Added: " + student.getName());
        }
    }

    @Override
    public Student findStudent(int id ){
        return students.get(id);
    }

    @Override
    public boolean removeStudent(int id){
        return students.remove(id) != null;    
    }

    @Override 
    public void showAll(){
        if(students.isEmpty()){
            System.out.println("No student found.");
            return ;
        }
        for(Student s : students.values()){
            s.displayInfo();
        }
    }
}
