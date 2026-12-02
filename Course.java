
public class Course {

    private String title;
    private String subject;
    private String teacher;
    private int roomNumber;

    public Course(String title, String subject, String teacher, int roomNumber) {
        this.title = title;
        this.subject = subject;
        this.teacher = teacher;
        this.roomNumber = roomNumber;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public String getTeacher() {
        return teacher;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String toString() {
        return title + " | " + subject + " | " + teacher + " | Room " + roomNumber;
    }
}
