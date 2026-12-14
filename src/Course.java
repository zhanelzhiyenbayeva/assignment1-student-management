
public class Course {


    private String courseName;
    private String instructor;
    private Student[] students;


    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;

        if (size > 0) {
            this.students = new Student[size];
        } else {
            this.students = new Student[1];
        }
    }


    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            if (s != null) {
                students[index] = s;
                System.out.println("Student added successfully.");
            } else {
                System.out.println("Student cannot be null.");
            }
        } else {
            System.out.println("Invalid index.");
        }
    }


    public double courseAverageGPA() {
        double totalGPA = 0.0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                totalGPA = totalGPA + students[i].getGpa();
                count++;
            }
        }

        if (count > 0) {
            return totalGPA / count;
        } else {
            return 0.0;
        }
    }

    public Student highestCreditStudent() {
        Student highest = null;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (highest == null ||
                        students[i].getCredits() > highest.getCredits()) {
                    highest = students[i];
                }
            }
        }

        return highest;
    }


    public String toString() {
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }

        return "Course Name: " + courseName +
                "\nInstructor: " + instructor +
                "\nNumber of Students: " + count +
                "\nAverage GPA: " + courseAverageGPA();
    }

}

