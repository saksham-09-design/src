package RunTimePolymorphysim;

public class GamingLaptop extends Laptop {
	private String graphicsCard;
	private int graphicsMemory;
	private int noOfFans;
	
	public GamingLaptop(int model, String name, String processor, int ram, String storage, String graphicsCard, int graphicsMemory, int noOfFans) {
		super(model, name, processor, ram, storage);
		this.graphicsCard = graphicsCard;
		this.graphicsMemory = graphicsMemory;
		this.noOfFans = noOfFans;
	}
	
	@Override
	public void showLaptop() {
		System.out.println("-----This is Derived Gaming Laptop Class-----");
		super.showLaptop();
		System.out.println("Graphics Card: "+graphicsCard);
		System.out.println("Graphics Memory: "+graphicsMemory+" GB");
		System.out.println("Number of Fans: "+noOfFans);
	}
}
