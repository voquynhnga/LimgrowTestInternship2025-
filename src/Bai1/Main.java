package Bai1;

import java.util.*;

public class Main {

    private static final Map<String, Integer> rankOrder = new HashMap<>();
    static {
        String[] ranks = {"A","2","3","4","5","6","7","8","9","T","J","Q","K"};
        for (int i = 0; i < ranks.length; i++) {
            rankOrder.put(ranks[i], i+1);
        }
    }

    private static boolean checkSanh(List<String> ranks) {
        if (ranks == null || ranks.size() != 5) return false;
        Set<String> unique = new HashSet<>(ranks);
        if (unique.size() != 5) return false;

        // chuyển sang index
        List<Integer> indexs = new ArrayList<>();
        for (String r : ranks) {
            Integer v = rankOrder.get(r);
            if (v == null) return false;
            indexs.add(v);
        }

        Collections.sort(indexs);
        boolean sanh = true;
        for (int i = 1; i < indexs.size(); i++) {
            if (indexs.get(i) - indexs.get(i - 1) != 1) {
                sanh = false;
                break;
            }
        }
        if (sanh) return true;

        // check 10-J-Q-K-A
        if (indexs.contains(1)) {
            for (int i = 0; i < indexs.size(); i++) {
                if (indexs.get(i) == 1) indexs.set(i, 14);
            }
            Collections.sort(indexs);
            sanh = true;
            for (int i = 1; i < indexs.size(); i++) {
                if (indexs.get(i) - indexs.get(i - 1) != 1) {
                    sanh = false;
                    break;
                }
            }
            return sanh;
        }

        return false;
    }


    public static String hangBai(String[] cards) {
        Map<String,Integer> rankCount = new HashMap<>();
        Map<Character,Integer> suitCount = new HashMap<>();
        for (String c : cards) {
            String rank = c.substring(0,c.length()-1);
            char suit = c.charAt(c.length()-1);
            rankCount.put(rank, rankCount.getOrDefault(rank,0)+1);
            suitCount.put(suit, suitCount.getOrDefault(suit,0)+1);
        }
        boolean isThung = suitCount.containsValue(5);
        List<String> ranks = new ArrayList<>(rankCount.keySet());
        boolean isSanh = checkSanh(ranks);

        List<Integer> counts = new ArrayList<>(rankCount.values());
        counts.sort(Collections.reverseOrder());
        String pattern = counts.toString();

        Map<String,String> patternMap = new HashMap<>();
        patternMap.put("[4, 1]","Tu quy");
        patternMap.put("[3, 2]","Cu lu");
        patternMap.put("[3, 1, 1]","Sam");
        patternMap.put("[2, 2, 1]","Thu");
        patternMap.put("[2, 1, 1, 1]","Doi");
        patternMap.put("[1, 1, 1, 1, 1]","Mau Thau");

        if (isSanh && isThung) return "Thung pha sanh";
        if (isThung) return "Thung";
        if (isSanh) return "Sanh";
        if (patternMap.containsKey(pattern)) return patternMap.get(pattern);
        return "Xin nhap dung cu phap!!!";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Nam la bai (ex: AC KD QH JS 8D): ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("dung")) {
                System.out.println("Ket thuc!!!");
                break;
            }
            String[] hand = line.split("\\s+");
            for (int i = 0;i < hand.length;i++) {
                hand[i] = hand[i].toUpperCase();
            }
            System.out.println("-> " + hangBai(hand));
        }
    }

}
