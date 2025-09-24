package Bai2;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    public static int checkXauHoanHao(int n, String xau){
        int count = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : xau.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (int t : map.values()) {
            if(t >= 2){
                count+=t*(t-1)/2; //to hop cua t: so truong hop xau tao duoc giua t ki tu
            }
        }
        return count;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Nhap n (hoac 'dung' de thoat): ");
            String nStr = sc.nextLine().trim();
            if (nStr.equalsIgnoreCase("dung")) {
                System.out.println("Ket thuc!!!");
                break;
            }

            if(!isNumeric(nStr)) {
                System.out.println("Nhap 1 so nguyen duong!!!");
                continue;
            }
            int n = Integer.parseInt(nStr);

            if (n < 2) {
                System.out.println("Nhap so lon hon hoac bang 2!!!");
                continue;
            }
            if (n > 1000000) {
                System.out.println("Nhap so nho hon hoac bang 1.000.000!!!");
                continue;
            }

            System.out.print("Nhap xau chu latin thuong: ");
            String xau = sc.nextLine().trim();
            if (xau.equalsIgnoreCase("dung")) {
                System.out.println("Ket thuc!!!");
                break;
            }

            if (xau.length() != n) {
                System.out.println("Nhap xau co do dai bang n!!!");
                continue;
            }

            int kq = checkXauHoanHao(n,xau.toLowerCase());
            System.out.println("So xau hoan hao: " + kq);
        }
    }

}
