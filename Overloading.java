public class Overloading {
    // FXN Overloading
    public static void main(String args[]) {
        Calculator calculate = new Calculator();
        System.out.println(calculate.sum(5, 6));
        System.out.println(calculate.sum((float)4.5,(float)3.5));
         System.out.println(calculate.sum(5, 6, 4));
    }
}

class Calculator {
    int sum(int a, int b) {
        return a + b;
    }

    float sum(float a, float b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }
}