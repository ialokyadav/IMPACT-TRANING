//overloading
class Student{
    void studentData(String name){
        System.out.println("Name : " + name);
    }
    void studentData(String[] std){
        System.out.println("Class : " + std[0]);
    }
    void studentData(int roll){
        System.out.println("Roll : " + roll);
    }

}

public class First{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.studentData("Alok Raj");
        String[] course = {"Btech cse"};
        s1.studentData(course);
        s1.studentData(25);

    }
}