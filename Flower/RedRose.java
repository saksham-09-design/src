package Flower;

public class RedRose extends Rose{
	private String leafSize;
	
	public RedRose(String color, int noOfPetals, String thornType, String leafSize) {
		super(color, noOfPetals, thornType);
		this.leafSize = leafSize;
	}
	
	public void showRedRose() {
		showRose();
		System.out.println("Leaf Size of this Red Rose is: "+leafSize+".");
	}
}
