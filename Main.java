public class Main {
    public static void main(String[] args) {
        GradeTracker gradeTracker = new GradeTracker();

        Student alice = new Student("Alice");
        alice.addGrade(85);
        alice.addGrade(90);

        Student bob = new Student("Bob");
        bob.addGrade(88);
        bob.addGrade(92);
        bob.addGrade(80);

        gradeTracker.addStudent(alice);
        gradeTracker.addStudent(bob);

        gradeTracker.displayReport();
    }
}