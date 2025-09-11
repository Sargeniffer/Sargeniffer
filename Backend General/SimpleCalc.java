public class SimpleCalc {
    public static void main (String [] args){
        int a = 10;
        int b = 10;

        System.out.println(addNumbers(a, b));
        System.out.println(subtractNumbers(a, b));
        System.out.println(multiplyNumbers(a, b));
        System.out.println(divideNumbers(a, b));
    }
    private static int addNumbers(int a, int b){
        return a + b;
    }
    private static int subtractNumbers(int a, int b){
        return a - b;
    }
    private static int multiplyNumbers(int a, int b){
        return a * b;
    }
    private static double divideNumbers(int a, int b){
        return a / b;
    }
}
