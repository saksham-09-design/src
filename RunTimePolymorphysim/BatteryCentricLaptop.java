package RunTimePolymorphysim;

public class BatteryCentricLaptop extends Laptop{
	private int battery;
	
	public BatteryCentricLaptop(int model, String name, String processor, int ram, String storage, int battery) {
		super(model, name, processor, ram, storage);
		this.battery = battery;
	}
	@Override
	public void showLaptop() {
		System.out.println("-----This is Derived Battery Centric Laptop Class-----");
		super.showLaptop();
		System.out.println("Battery: "+battery+" WHr");
	}
}
