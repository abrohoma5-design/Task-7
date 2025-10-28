class Person {
    final String universityName = "Global Tech University"; // final variable

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    final void displayUniversity() { // final method
        System.out.println("University: " + universityName);
    }

    void introduce() {
        System.out.println("Hi, I'm " + name + ", age " + age);
    }

    public String getUniversityName() {
        return universityName;
    }
}