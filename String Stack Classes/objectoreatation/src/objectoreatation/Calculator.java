package objectoreatation;

public class Calculator {
	    int num1 = 10;
	    int num2 = 20;

	    public void add() {
	        System.out.println("Addition: " + (num1 + num2));
	    }

	    public void sub() {
	        System.out.println("Subtraction: " + (num1 - num2));
	    }

	    public void mul() {
	        System.out.println("Multiplication: " + (num1 * num2));
	    } 

	    public void div() {
	        if (num2 != 0) {
	            System.out.println("Division: " + (num1 / num2));
	        } else {
	            System.out.println("Cannot divide by zero");
	        }
	    }

	    public void rem() {
	        System.out.println("Remainder: " + (num1 % num2));
	    }

	    public void avg() {
	        double average = (num1 + num2) / 2.0;
	        System.out.println("Average: " + average);
	    }
}
