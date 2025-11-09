import java.util.Scanner;
public class scenario1 {
    public static int poz(int k) {
        if (k <= 0) {
            k = k * -1;
        }
        return k;
    }

    public static int sumDigits(int a) {
        if (a < 10) return a;
        return a % 10 + sumDigits(a / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int b = sc.nextInt();
        b = poz(b);
        System.out.println("The sum of the digits of the entered number is: " + sumDigits(b));
    }
}
