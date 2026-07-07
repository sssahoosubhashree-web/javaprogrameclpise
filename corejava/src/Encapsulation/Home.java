package Encapsulation;

class Tv {
	private int volume;
	private int brightness;
	//special setter provided by java
	 public Tv(int volume,int brightness)
	 {
		 System.out.println("inside parameter const");
		 if (volume<=50 && brightness<=60) {
			 this.volume=volume;
		 this.brightness=brightness;
		 System.out.println(this.volume);
		 System.out.println(this.brightness);
		 
			
		 }
		 else {
			 System.out.println("Volume and brightness should be in lesser than 50 and 60");
}
//	public int getVolume() {
//		return volume;
//	}



//	public void setVolume(int volume) {
//	if(volume<=50)
//	{
//		this.volume=volume;
//	}
//	else
//	{
//		System.out.println("Volume can't be greater 50");
//	}
//	}


//
//	public int getBrightness() {
//		return brightness;
//	}



//	public void setBrightness(int brightness) {
//		if(volume<=50)
//		{
//			this.brightness=brightness;
//		}
//		else
//		{
//			System.out.println("Brightness can't be greater 50");
//		}
//		}
	 }



	public void WatchMovie() {
		System.out.println("Wtching movie in a Tv");
	}



	public int getVolume() {
		// TODO Auto-generated method stub
		return volume;
	}



	public int getBrightness() {
		// TODO Auto-generated method stub
		return  brightness;
	}
}

public class Home {
	public static void main(String[] args) {
		Tv t = new Tv(100,90);
		//Tv t=new Tv();
		
//		t.setVolume(50);;
//		t.setBrightness(60);
//		System.out.println(t.getVolume());
//		System.out.println(t.getBrightness());
		System.out.println(t.getVolume());
		System.out.println(t.getBrightness());

	}
} 
