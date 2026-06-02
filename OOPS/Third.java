//multilevel inheritence
class University{
    void about(){
        System.out.println("University offer the various type of degree ");
    }
}

class College extends University{
    void aboutCollege(){
        System.out.println("College offer degree in specified feild");
    }
}

class Class extends College{
    void aboutClass(){
        System.out.println("Class where Student can studies of various subject of specified field");
    }
}

public class Third{
    public static void main(String[] args) {
        Class btech = new Class();
        btech.aboutClass();
        btech.aboutCollege();
        btech.about();
    }
}