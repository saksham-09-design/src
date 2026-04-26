package Flower;

public class Rose extends Flower{
	private String thornType;
	
	public Rose(String color, int noOfPetals, String thornType) {
		super(color, noOfPetals);
		this.thornType = thornType;
	}
	
	public void showRose() {
		showFlower();
		System.out.println("Thor Type of this Rose is: "+thornType+".");
	}
}
