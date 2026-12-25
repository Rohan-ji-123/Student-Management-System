import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("Student Managment System");
            System.out.println("1. Add student");
            System.out.println("2. View all student");
            System.out.println("3. Update student ");
            System.out.println("4. Delete Student ");
            System.out.println("5. Exit");


            String choice = sc.nextLine();

            if(choice.equals("1")){
                System.out.print("Enter id: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter gmail: ");
                String email = sc.nextLine();
                System.out.print("Enter roll no: ");
                int rollNo = Integer.parseInt(sc.nextLine());

                dao.addStudent(new Student(id,name,email,rollNo));

            }else if (choice.equals("2")){
                List<Student> students = dao.getAllStudents();
                if (students.isEmpty()){
                    System.out.println("No student found.");
                }else{
                    for(Student s : students){
                        s.displayInfo();
                    }
                }

            } else if (choice.equals("3")) {
                System.out.print("Enter id of student to update: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.print("Enter new name: ");
                String name = sc.nextLine();
                System.out.print("Enter new email: ");
                String email = sc.nextLine();
                System.out.print("Enter new roll no: ");
                int rollNo = Integer.parseInt(sc.nextLine());

                dao.updateStudent(new Student(id, name, email, rollNo));
            
            } else if (choice.equals("4")) {
                System.out.print("Enter id of student to delete: ");
                int id = Integer.parseInt(sc.nextLine());
                dao.deleteStudent(id);

            } else if (choice.equals("5") || choice.equals("Exit")) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Invalid option. Try again.");
            }

        }
        sc.close();
    }
}

// Run code

// javac -cp ".;lib/*" *.java
// java -cp ".;lib/*" Main