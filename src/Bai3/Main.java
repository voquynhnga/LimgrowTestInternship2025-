package Bai3;

import java.util.Scanner;

public class Main {
    static final int MOD = 1000000007;

    public static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    public static int Socach(int N, int K){
        int[] count = new int[N+1];
        count[0] = 1; // 1 cach o bac 0

        for (int i = 1; i <= N; i++) { //bac i
            long sum = 0;
            for (int j = 1; j <= K; j++) {
                if (i - j >= 0) { //so buoc k qua so bac
                    sum += count[i - j]; //cong cho cac cach de len cac bac truoc i //quy hoach dong
                }
            }
            count[i] = (int)(sum % MOD);
        }

        return count[N];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Nhap N (hoac go 'dung' de ket thuc): ");
            String nStr = sc.nextLine().trim();
            if (nStr.equalsIgnoreCase("dung")) {
                System.out.println("Ket thuc!!!");
                break;
            }

            System.out.print("Nhap K: ");
            String kStr = sc.nextLine().trim();
            if (kStr.equalsIgnoreCase("dung")) {
                System.out.println("Ket thuc!!!");
                break;
            }

            if(!isNumeric(nStr) || !isNumeric(kStr)){
                System.out.println("Nhap so nguyen hopw le!!!");
                continue;
            }

            int n = Integer.parseInt(nStr);
            int k = Integer.parseInt(kStr);

            if (n < 1 || k < 1) {
                System.out.println("N, K phai >= 1");
                continue;
            }
            if (n > 100000 || k > 100) {
                System.out.println("N <= 100000, K <= 100!!!");
                continue;
            }

            int kq = Socach(n, k);
            System.out.println("So cach: " + kq);

        }
    }
}
