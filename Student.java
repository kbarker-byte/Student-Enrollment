
public class Student {

    private int id;
    private String firstName;
    private String lastName;
    private int gradYear;

    private Course course1;
    private Course course2;
    private Course course3;
    private Course course4;
    private Course course5;

    private static int nextId = 0;

    public Student(String firstName, String lastName, int gradYear,
                   Course course1, Course course2, Course course3,
                   Course course4, Course course5) {

        id = nextId;
        nextId++;

        this.firstName = firstName;
        this.lastName = lastName;
        this.gradYear = gradYear;

        this.course1 = course1;
        this.course2 = course2;
        this.course3 = course3;
        this.course4 = course4;
        this.course5 = course5;
    }

    public boolean isEnrolledIn(Course course) {
        return course1 == course ||
               course2 == course ||
               course3 == course ||
               course4 == course ||
               course5 == course;
    }

    public static boolean takesSubject(Student student, String subject) {
        return student.course1.getSubject().equals(subject) ||
               student.course2.getSubject().equals(subject) ||
               student.course3.getSubject().equals(subject) ||
               student.course4.getSubject().equals(subject) ||
               student.course5.getSubject().equals(subject);
    }

    public String toString() {
        return id + " - " + firstName + " " + lastName +
               " (Class of " + gradYear + ")\n" +
               "1. " + course1 + "\n" +
               "2. " + course2 + "\n" +
               "3. " + course3 + "\n" +
               "4. " + course4 + "\n" +
               "5. " + course5 + "\n";
    }
}
