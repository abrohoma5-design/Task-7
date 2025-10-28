public class University {
    public University() {
    }

    public static void main(String[] args) {
        Student student = new Student("Alice", 20, "Computer Science");
        Professor professor = new Professor("Dr. Smith", 45, "Engineering");

        student.displayUniversity();
        student.introduce();

        System.out.println();

        professor.displayUniversity();
        professor.introduce();


    }
}
