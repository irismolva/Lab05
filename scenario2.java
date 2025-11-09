import java.util.Scanner;
public class scenario2 {
    public static long power(long base, int exp ){
        if(exp==0) return 1;
        return base * power(base,exp-1);
    }
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base:");
        int b = sc.nextInt();
        System.out.println("Enter the exp.:");
        int e = sc.nextInt();
        System.out.println("The power :" + power(b, e));
    }
}
