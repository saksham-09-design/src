package ExceptionHandeling;

public class Exception_Flow {
    public static void main(String[] args) {
        System.out.println("Main Start");
       Exception_Flow main = new Exception_Flow();
       main.methodA();
       System.out.println("Main End");

    }

    public void methodA(){
        System.out.println("MethodA Start");
        try {
            methodB();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Exception Handled");
        }
        System.out.println("MethodA End");
    }

    public void methodB(){
        System.out.println("MethodB Start");
        methodC();
        System.out.println("MethodB End");
    }

    public void methodC(){
        System.out.println("MethodC Start");
        methodD();
        System.out.println("MethodC End");
    }

    public void methodD(){
        System.out.println("MethodD Start");
        System.out.println(30 / 0);
        System.out.println("MethodD End");
    }
}