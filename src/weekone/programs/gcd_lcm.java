package weekone.programs;

public class gcd_lcm {

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        int gcd = GCD(a , b);

        int lcm = (a * b) / gcd;
        System.out.print(lcm);

    }

    static int GCD(int a, int b ){
        while (b != 0) {
            int temp = b;
            b= a % b;
            a = temp;
        }
        return a;
    }
}
