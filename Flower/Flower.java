package Flower;

public class Flower {
	private String color;
	private int noOfPetals;
	
	public Flower(String color, int noOfPetals) {
		this.color = color;
		this.noOfPetals = noOfPetals;
	}
	
	public void showFlower() {
		System.out.println("Flower of color "+color+" having "+noOfPetals+" Petals.");
	}
}
