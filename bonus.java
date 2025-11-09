import java.util.Scanner;
public class bonus {
    public static int fib(int a) {
        if (a == 1) return 1;
        if(a==0) return 0;
        return fib(a-1) + fib(a-2);

    }
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number: ");
        int k=sc.nextInt();
        System.out.println("fib "+ k + " is " + fib(k));
    }
}
