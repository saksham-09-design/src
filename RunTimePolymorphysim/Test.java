package RunTimePolymorphysim;

public class Test {
	public static void main(String args[]) {
		Laptop l;
		GamingLaptop gl = new GamingLaptop(2019, "Asus ROG Strix G6", "i7-9750H", 16, "256 GB NVMe - 1 TB HDD", "Nvidia GTX 1650", 4, 2);
		BatteryCentricLaptop bcl = new BatteryCentricLaptop(2020, "HP Elitebook G6","i5-8250U", 16, "256 NVMe", 98);
		l = gl;
		l.showLaptop();
		l = bcl;
		l.showLaptop();
	}
}
