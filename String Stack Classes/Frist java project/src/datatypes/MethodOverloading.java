package datatypes;

public class MethodOverloading {

    public static void main(String[] args) {
        int a = 10, b = 30, c = 40;
        float d = 3.1f, e = 3.2f;
        double g = 2.11, h = 3.22;
        System.out.println(a+a);
        System.out.println(c+d);
        System.out.println(b+c);
        System.out.println(a-c);
        
    }

    public static int add(int x, int y) {
        return x + y;
    }

    public static float add(float x, float y) {
        return x + y;
    }

    public static double add(double x, double y) {
        return x + y;
    }
}