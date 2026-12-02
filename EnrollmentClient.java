public class EnrollmentClient {
    public static void main(String[] args) {
        Course csA = new Course("AP Computer Science A", "Computer Science", "Mr. Gorton", 107);
        Course csB = new Course("AP Computer Science A", "Computer Science", "Mr. Nam", 108);
        Course math = new Course("Precalculus", "Math", "Mr. Nam", 202);
        Course english = new Course("American Literature", "English", "Ms. Wilner", 301);
        Course history = new Course("US History", "History", "Mr. Latham", 402);
        Course physics = new Course("Physics", "Science", "Dr. Dixon", 208);
        Course stats = new Course("Statistics", "Math", "Mr. Smith", 203);

        Student alex = new Student("Alex", "Morgan", 2028, csA, math, english, history, physics);
        Student jordan = new Student("Jordan", "Taylor", 2027, csB, stats, english, history, math);
        Student bailey = new Student("Bailey", "Mack", 2028, english, history, physics, stats, math);
         
        // Part A - output the students and the courses they take
        System.out.println("=== Part A ===");
        System.out.println(alex);
        System.out.println(jordan);
        System.out.println(bailey);
        System.out.println();

        // Part B
        System.out.println("=== Part B ===");
        System.out.println("Alex is enrolled in physics: " + alex.isEnrolledIn(physics));
        System.out.println("Bailey is enrolled in physics: " + bailey.isEnrolledIn(physics));
        System.out.println();

        // Part C
        System.out.println("=== Part C ===");
        System.out.println("Alex and Jordan both take Computer Science: "
                + (Student.takesSubject(alex, "Computer Science") && Student.takesSubject(jordan, "Computer Science")));
        System.out.println("Alex and Bailey both take Comp Sci: "
                + (Student.takesSubject(alex, "Computer Science") && Student.takesSubject(bailey, "Computer Science")));
        System.out.println();  
    }
}
