package backend;

public class BlackJack {
    public static int blackJack (int a, int b){
        if (a > 21 && b > 21){
            return 0;
        }
        if (a > 21){
            return b;
        }
        if (b > 21){
            return a;
        }
        return Math.max(a, b);
    }

    public static void main (String [] args){
        System.out.println(blackJack(5, 12));
        System.out.println(blackJack(20, 18));
        System.out.println(blackJack(1, 22));
        System.out.println(blackJack(22, 23));
    }
}
