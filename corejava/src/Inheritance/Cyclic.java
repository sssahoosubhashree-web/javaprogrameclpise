package Inheritance;
class CyclicClass extends CyclicClass {

    void display() {
        System.out.println("This is cyclic inheritance example");
    }

    public static void main(String[] args) {
        CyclicClass obj = new CyclicClass();
        obj.display();
    }
}


