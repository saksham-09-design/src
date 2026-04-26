package interfaces;

public class MultipleInheritanceUsingInterface implements Simple_Interface, SecondInterface{
	public void showYourSelf() {
		System.out.println(sen+" I am implementing the Simple_Interface");
	}
	
	public void showFromSecondInterface() {
		System.out.println(sent+" I am implementing the SecondInterface");
	}
}
