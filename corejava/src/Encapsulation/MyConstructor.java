package Encapsulation;

class Tv2 {
	private int volume;
	private int brightness;

	public Tv2(int volume, int brightness) {
		if (volume <= 50 && brightness <= 60) {
			this.volume = volume;
			this.brightness = brightness;
			System.out.println(this.volume);
			System.out.println(this.brightness);

		} else {
			System.out.println("Volume and brightness should be in lesser than 50 and 60");
		}

	}

	public void WatchMovie() {
		System.out.println("Wtching movie in a Tv");
	}
}

public class MyConstructor {
	public static void main(String[] args) {
		Tv2 t = new Tv2(50, 60);

	}
}
