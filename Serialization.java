import java.io.*;

// Step 1: Create Student class that implements Serializable
class Student implements Serializable {
    private static final long serialVersionUID = 1L;  // For version control

    int studentID;
    String name;
    double grade;

    // Constructor
    public Student(int studentID, String name, double grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    // Method to display student details
    void displayInfo() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }
}

public class StudentSerializationDemo {
    public static void main(String[] args) {
        // Step 2: Create a Student object
        Student s1 = new Student(101, "Shivam kumar", 9.2);

        // Serialization
        try {
            FileOutputStream fileOut = new FileOutputStream("student.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(s1); // Serialize object
            out.close();
            fileOut.close();
            System.out.println("✅ Student object has been serialized and saved to student.ser");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try {
            FileInputStream fileIn = new FileInputStream("student.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            Student s2 = (Student) in.readObject(); // Deserialize object
            in.close();
            fileIn.close();

            System.out.println("\n✅ Student object has been deserialized.");
            System.out.println("Student Details:");
            s2.displayInfo(); // Print student data
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
