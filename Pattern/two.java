package Pattern;

import java.util.Scanner;

public class two {
    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("Enter a Number: ");
//        int n = in.nextInt();
        int n = 5;
//        print(n);
//        print2(n);
//        print3(n);
        print4(n);
    }

    static void print(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < i+2; j++) {
                System.out.print(j);
            }
            System.out.println(" ");
        }
    }
    
    static void print2(int m){
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print(i+1);
            }
            System.out.println();
        }
    }

    static void print3(int n){
        for (int i = 0; i < n; i++) {
            for (int j = n-i; j > 0; j--) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void print4(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
}