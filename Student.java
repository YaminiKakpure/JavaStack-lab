class Student {

    // Data members
    String name;
    int rollNo;
    double marks;

    // Constructor
    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println("Name    : " + name);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Marks   : " + marks);
    }

    // Main method
    public static void main(String[] args) {

        // Creating an object
        Student student1 = new Student("Yamini", 101, 89.5);

        // Calling method using object
        student1.displayDetails();
    }
}