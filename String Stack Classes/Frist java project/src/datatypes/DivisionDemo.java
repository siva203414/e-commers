public class DivisionDemo {

    public int divisionByTwo(int num) {
        
        return num >> 1; 
    }

    public static void main(String[] args) {
        DivisionDemo demo = new DivisionDemo();
        int num = 10;
        System.out.println("Result: " + demo.divisionByTwo(num)); //
    }
}