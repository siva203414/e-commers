package objectoreatation;

public class FanApp {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fan f1 = new Fan();
		Fan f2 = new Fan();
		
		f1.noOfWings = 3;
		f1.color = "Brown";
		f1.cost = 1999;
		f1.brand = "USHA";
		
		f2.noOfWings = 5;
		f2.color = "White";
		f2.cost = 2999;
		f2.brand = "Crompton";
		
		System.out.println(f1.noOfWings + " " + f1.color + " " + f1.cost + " " + f1.brand);
		f1.rotate();
		f1.givesAir();
		System.out.println(f2.noOfWings + " " + f2.color + " " + f2.cost + " " + f2.brand);
		f2.rotate();
		f2.givesAir();
	}

}
