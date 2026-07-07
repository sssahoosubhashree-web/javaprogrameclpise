package Encapsulation;

class Tv1 {

    private int volume;
    private int brightness;

    // Parameterized constructor
    public Tv1(int volume, int brightness) {
        System.out.println("Inside parameterized constructor");

        if (volume <= 50 && brightness <= 60) {
            this.volume = volume;
            this.brightness = brightness;
            System.out.println("The volume is " + this.volume);
            System.out.println("The brightness is " + this.brightness);
        } else {
            System.out.println("Volume and brightness should be <= 50 and 60");
        }
    }

    // Default constructor
    public Tv1() {
        this(50, 60); // constructor chaining
        System.out.println("Inside default constructor");
    }

    // Getter methods
    public int getVolume() {
        return volume;
    }

    public int getBrightness() {
        return brightness;
    }
}

public class Constructor {

    public static void main(String[] args) {

        Tv1 t = new Tv1();

        System.out.println("Final Volume: " + t.getVolume());
        System.out.println("Final Brightness: " + t.getBrightness());
    }
}