class Student {

    String name;
    int exam1;
    int exam2;
    int exam3;

    // Constructor
    public Student(String name, int exam1, int exam2, int exam3) {
        this.name = name;
        this.exam1 = exam1;
        this.exam2 = exam2;
        this.exam3 = exam3;
    }

    // Method to compute average
    public double getAverage() {
        return (exam1 + exam2 + exam3) / 3.0;
    }

    // Method to display student info
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Exam1: " + exam1);
        System.out.println("Exam2: " + exam2);
        System.out.println("Exam3: " + exam3);
        System.out.printf("Average: %.2f%n", getAverage());
        System.out.println("----------------------");
    }
}

public class StudentArrayDemo {

    public static void main(String[] args) {

        // Array of Student objects
        Student[] students = new Student[4];

        // Storing data
        students[0] = new Student("Student1", 97, 92, 93);
        students[1] = new Student("Student2", 72, 85, 91);
        students[2] = new Student("Student3", 95, 89, 90);
        students[3] = new Student("Student4", 77, 65, 73);

        // Display all students
        for (int i = 0; i < students.length; i++) {
            students[i].display();
        }
    }
}