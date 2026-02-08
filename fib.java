import java.util.Scanner;

public class fib {
    public static void main(String[] args) {
        System.out.print("Enter the required indexed number:- ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        // System.out.println(n);
        int a = 0;
        int b = 1;
        int c = 0;
        
        for(int i = 0; i < n-1; i++){
            c = a + b;
            a = b;
            b= c;
            
        }
        System.out.println("Fibinacco Number Is:- "+ c);
    }
}