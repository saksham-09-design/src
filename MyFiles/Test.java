package MyFiles;

public class Test {
	public static void main(String args[]) {
		System.out.println("-----Car 1-----");
		CarClass c1 = new CarClass();
		c1.showCar();
		System.out.println("Car Number: "+CarClass.count);
		System.out.println("-----Car 2-----");
		CarClass c2 = new CarClass(2020, "Luxury", 150);
		c2.showCar();
		System.out.println("Car Number: "+CarClass.count);
		System.out.println("-----Car 3-----");
		CarClass c3 = new CarClass(2026, "Sports", 350);
		c3.showCar();
		System.out.println("Car Number: "+CarClass.count);
	}
}
