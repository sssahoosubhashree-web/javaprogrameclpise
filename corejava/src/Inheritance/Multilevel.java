package Inheritance;

class Grandfather {
    void land() {
        System.out.println("Grandfather's Land");
    }
}

class Father extends Grandfather {
    void house() {
        System.out.println("Father's House");
    }
}

class Son extends Father {
    void bike() {
        System.out.println("Son's Bike");
    }
}

public class Multilevel {
    public static void main(String[] args) {
        Son s = new Son();
        
        s.land();   
        s.house();  
        s.bike();   
    }
}
