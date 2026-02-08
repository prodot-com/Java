package Pattern;

public class four {
    public static void main(String[] args) {
        int n = 5;
        print6(n);
    }

    static void print(int n) {
        for (int i = 1; i <= 2*n-1; i++) {
            int stars = i;
            if(i > n) stars = 2*n -i;
            for (int j = 1; j <= stars; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    
    static void print2(int n){
        int start = 1;
        for (int i = 0; i < n; i++) {
            if(i % 2 == 0) start = 1;
            else start = 0;
            for (int j = 0; j < i+1; j++) {
                System.out.print(start);
                start = 1- start;
            }
            System.out.println();
        }
    }

    static void print3(int n){
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print(j+1);
            }
            for (int j = 0; j < ((n-1)*2 - (i+1)*2); j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i+1; j++) {
                System.out.print(i+1 -j);
            }
            System.out.println();
        }
    }

    static void print4(int n){
        int num = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print(num + " ");
                num += 1;
            }
            System.out.println();
        }
    }

    static void print5(int n){
        for (int i = 0; i < n; i++) {
            char c = 'A';
            for (int j = 0; j < i+1; j++) {
                System.out.print(c);
                ++c;
            }
            System.out.println();
        }
    }

    static void print6(int n){
        for (int i = 0; i < n; i++) {
            char c = 'A';
            for (int j = 0; j < n-i; j++) {
                System.out.print(c);
                ++c;
            }
            System.out.println();
        }
    }

}