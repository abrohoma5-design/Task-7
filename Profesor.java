class Professor extends Person {
    String department;

    public void setDepartment(String department) {
        this.department = department;
    }

    Professor(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    void introduce() {
        super.introduce();
        System.out.println("I teach in the " + department + " department.");
    }
}