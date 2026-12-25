import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private int rollNO;

    public Student(int id, String name, String email, int rollNO) {
        super(id, name, email);
        this.rollNO = rollNO;
    }

    public int getRollNo() {
        return rollNO;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student: " + name + " | RollNo : " + rollNO + " | Email " + email);
    }
}
