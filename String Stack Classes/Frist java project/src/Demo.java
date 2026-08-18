public class Demo {

    public int multiply(int a, int b) {
       
        return a << 1; 
    }

    public static void main(String[] args) {
        Demo demo = new Demo();
        int num = 5;
        System.out.println("Result: " + demo.multiply(num, 0)); 
    }
}