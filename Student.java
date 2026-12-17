
class Student {

    int id;
    String name;

    static int count = 0;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        count++;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }

    static void totalStudents() {
        System.out.println("Total Students: " + count);
    }
}

class Main {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Ravi");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Arun");
        Student s4 = new Student(104, "Divya");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.totalStudents();
    }
}
