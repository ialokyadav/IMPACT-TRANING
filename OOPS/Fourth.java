//overloading
class Add{
    void add(int a, int b){
        System.out.println(a + b);
    }
    void add(int a, int b, int c){
        System.out.println(a + b + c);
    }
}

public class Fourth{
    public static void main(String[] args) {
    Add a = new Add();
    a.add(2, 3);
    a.add(4, 5, 6);
    }
}