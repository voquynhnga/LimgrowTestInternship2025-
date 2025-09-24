package Bai4;

import java.util.HashMap;
import java.util.*;


public class Main {

    public static String Kiemtra(int n, int k, String s){
        HashMap<Character, Integer> freq = new HashMap<>();
        for(char c : s.toCharArray()){
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        int kituLe = 0;
        for (int f : freq.values()) {
            if (f % 2 != 0) kituLe++;
        }

        // So ki tu con lai sau khi xoa k ki tu
        int m = n - k;

        int le;
        if(m%2 == 0){
            le = 0;
        }
        else{
            le = 1;
        }

        if (kituLe - k <= le) { //Neu tru k ki tu di thi so ki tu le con lai phai <= le(so ki tu le duoc cho phep)
            return "YES";
        } else {
            return "NO";
        }

    }


    public static void main(String[] args) {
        final Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        for (int test = 0; test < t; test++) {
            String[] nk = sc.nextLine().trim().split("\\s+");
            int n = Integer.parseInt(nk[0]);
            int k = Integer.parseInt(nk[1]);
            String s = sc.nextLine().trim();
            System.out.println(Kiemtra(n, k,s));
        }
    }
}
