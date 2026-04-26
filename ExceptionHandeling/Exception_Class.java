package ExceptionHandeling;

public class Exception_Class {
    public static void main(String[] args) {
        System.out.println("Main Start");
       Exception_Class main = new Exception_Class();
       main.methodA();
       System.out.println("Main End");

    }

    public void methodA(){
        System.out.println("MethodA Start");
        methodB();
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