package Pattern;

public class five {
    public static void main(String[] args) {
        int n = 5;
//        print(n);
        print3(n-1);
        print4(n);
    }

    static void print(int n){
        char c ='A';
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print(c);
            }
            c++;
            System.out.println();
        }
    }

    static void print2(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-(i); j++) {
                System.out.print(" ");
            }
            for (int j = 65; j < 65+i; j++) {
                System.out.print((char)j);
            }
            for (int j = 65; j < 66; j++) {
                System.out.print((char)(j+i));
            }
            for (int j = 65; j < 65+i; j++) {
                System.out.print((char)(j+(i-1)));
            }
            for (int j = 0; j < n-(i); j++) {
                System.out.print(" ");
            }
            System.out.println();
        }

    }

    static void print3(int n) {
        for (int i = 0; i < n; i++) {

            // spaces
            for (int s = 0; s < n - i - 1; s++) {
                System.out.print(" ");
            }

            // increasing characters
            char c = 'A';
            for (int j = 0; j <= i; j++) {
                System.out.print(c++);
            }

            // decreasing characters
            c -= 2;
            for (int j = 0; j < i; j++) {
                System.out.print(c--);
            }

            System.out.println();
        }
    }

    static void print4(int n){
        char c = 'E';
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print(c);
            }
            c--;
            System.out.println();
        }
    }

}
