package MyFiles;

public class CarClass {
	private int model;
	private String type;
	private int topSpeed;
	static int count = 0;
	
	public CarClass(int m, String t, int ts) {
		this.model = m;
		this.type = t;
		this.topSpeed = ts;
		count++;
	}
	
	public CarClass() {
		this.model = 2025;
		this.type = "Sedan";
		this.topSpeed = 180;
		count++;
	}
	
	public void showCar() {
		System.out.println("Model: "+this.model);
		System.out.println("Type: "+this.type);
		System.out.println("Top Speed: "+this.topSpeed);
	}
}