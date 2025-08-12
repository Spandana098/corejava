package variables;

public class variable_java {



	
		 int a = 10; // Instance variable

		    void print() {
		        String msg = "hello";
		        System.out.println(msg);
		    }

		    static String message = "hello students"; // Static variable

		    public static void main(String[] args) {
		    	variable_java  obj = new variable_java ();
		        System.out.println("The value of a: " + obj.a);
		        obj.print();
		        System.out.println(message);
	}

}

