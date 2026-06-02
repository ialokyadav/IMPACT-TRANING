//inheritence
class Animal{
    void eat(){
        System.out.println("All the living animals are eat something");
    }
}

class Dog extends Animal{
    void sound(){
        System.out.println("Dog is barking");
    }
}

public class Second{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.sound();
    }
}