package backend;

public class UniqueSum {
//Method to check if each input value is unique, duplicates are excluded
    public static int calculateUniqueSum(int a, int b, int c){
        int sum = 0;

        if (a != b && a != c){
            sum += a;
        }
        if (b != a && b != c){
            sum += b;
        }
        if (c != a && c != b){
            sum += c;
        }

        return sum;
    }

    public static void main (String[] args){
        int result1 = calculateUniqueSum(1, 2, 3);
        int result2 = calculateUniqueSum(3, 3, 3);
        int result3 = calculateUniqueSum(1, 1, 2);

        System.out.println("Result 1: " + result1);
        System.out.println("Result 2: " + result2);
        System.out.println("Result 3: " + result3);
    }
}
