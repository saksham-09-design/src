package RunTimePolymorphysim;

public class Laptop {
	private int model;
	private String name;
	private String processor;
	private int ram;
	private String storage;

	public Laptop(int model, String name, String processor, int ram, String storage) {
		this.model = model;
		this.name = name;
		this.processor = processor;
		this.ram = ram;
		this.storage = storage;
	}
	public void showLaptop() {
		System.out.println("Model: "+model);
		System.out.println("Name: "+name);
		System.out.println("Processor: "+processor);
		System.out.println("RAM: "+ram+" GB");
		System.out.println("Storage: "+storage);
	}
}
