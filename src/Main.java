
public class Main {

    public static void main(String[] args) {

        // Create students
        Student student1 = new Student("Ali", "S001", "Computer Science");
        Student student2 = new Student("Sara", "S002", "Information Technology");
        Student student3 = new Student("John", "S003", "Software Engineering");

        // Update GPA
        student1.updateGPA(3.8);
        student2.updateGPA(3.2);
        student3.updateGPA(3.6);

        // Add credits
        student1.addCredits(30);
        student2.addCredits(25);
        student3.addCredits(40);

        // Display student information
        System.out.println("STUDENTS");

        System.out.println(student1);
        System.out.println();

        System.out.println(student2);
        System.out.println();

        System.out.println(student3);
        System.out.println();

        // Check honors
        System.out.println("HONORS");

        System.out.println("Ali honors: " + student1.isHonors());
        System.out.println("Sara honors: " + student2.isHonors());
        System.out.println("John honors: " + student3.isHonors());

        // Create course
        Course course = new Course("Object Oriented Programming", "Mr. Smith", 3);

        // Add students to course
        course.addStudent(student1, 0);
        course.addStudent(student2, 1);
        course.addStudent(student3, 2);

        // Display course information
        System.out.println();
        System.out.println("Course Information");
        System.out.println(course);

        // Find highest credit student
        System.out.println();
        System.out.println("HIGHEST CREDIT STUDENT");

        Student highest = course.highestCreditStudent();

        if (highest != null) {
            System.out.println(highest);
        } else {
            System.out.println("No students in this course.");
        }

        // Calculate average GPA
        System.out.println();
        System.out.println("Average GPA: " + course.courseAverageGPA());

        // Create array of students
        Student[] studentArray = {student1, student2, student3};

        // Array processing methods
        System.out.println();
        System.out.println("ARRAY METHODS");

        System.out.println("Top student: " + getTopStudent(studentArray).getName());
        System.out.println("Honors students: " + countHonors(studentArray));
        System.out.println("Total credits: " + totalCredits(studentArray));

    }

    // Get student with highest GPA
    public static Student getTopStudent(Student[] arr) {
        Student top = null;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }

        return top;
    }

    // Count honors students
    public static int countHonors(Student[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }

        return count;
    }

    // Calculate total credits
    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total = total + arr[i].getCredits();
            }
        }

        return total;
    }

}
