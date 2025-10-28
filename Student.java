class Student extends Person {
    String major;

    Student(String name, int age) {
        super(name, age);
    }

    Student(String name, int age, String major) {
        super(name, age); // calling superclass constructor
        this.major = major;
    }

    void introduce() {
        super.introduce(); // calling superclass method
        System.out.println("I'm studying " + major);
    }
}