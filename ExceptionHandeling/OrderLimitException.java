package ExceptionHandeling;

public class OrderLimitException extends Exception{

	private static final long serialVersionUID = 1L;

	@Override
	public String getMessage(){
		return "Can't place more than 3 Orders";
	}
}
