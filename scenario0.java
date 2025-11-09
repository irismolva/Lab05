import java.util.Scanner;
public class scenario0 {
    public static int factorial (int a){
        if(a==0) return 1;
        return factorial(a-1)* a;
    }public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int m=sc.nextInt();
        System.out.println("The factorial of entered number is : "+factorial(m));

    }
}
