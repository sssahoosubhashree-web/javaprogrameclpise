package Inheritance;

class Daddy {
    public void writes() {
        System.out.println("Dad writes in right hand");
    }
}

class Mom {
    public void writes() {
        System.out.println("Mom writes in left hand");
    }
}

public class Multiple {
    public static void main(String[] args) {

        Daddy d = new Daddy();
        d.writes();

        Mom m = new Mom();
        m.writes();
    }
}
