import java.util.Scanner;  //untuk menerima input dari user

public class DataTypes {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int T;
        T = scan.nextInt();

        long[] n = new long[T];
        String[] notFitted = new String[T];
        int i;
        boolean[] tipeData = new boolean[T];
        for (i = 0; i < T; i++) {
            try {
                n[i] = scan.nextLong();
                tipeData[i] = true;
            } catch(Exception e) {  // jika input data long gagal, maka bagian ini akan dieksekusi
                notFitted[i] = scan.next();
                tipeData[i] = false;
            }

        }

        for (i = 0; i < T; i++) {
            if (tipeData[i]) {  // jika tipeData true, maka bagian ini akan dieksekusi
                System.out.println(n[i] + " can be fitted in:");
                if (n[i] >= -128 && n[i] <= 127) {
                    System.out.println("* byte");
                }
                if (n[i] >= -32768 && n[i] <= 32767) {
                    System.out.println("* short");
                }
                if (n[i] >= -2147483648 && n[i] <= 2147483647) {
                    System.out.println("* int");
                }
                System.out.println("* long");
            }
            else { // jika tipeData false, maka bagian ini akan dieksekusi
                System.out.println(notFitted[i] + " can't be fitted anywhere.");
            }
        }
    }
}
