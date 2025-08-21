import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Arrays_Hashing {

    public static void printArr(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ,");
        }
        System.out.println();
    }

    public static boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!hs.add(nums[i])) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> countS = new HashMap<>();
        HashMap<Character, Integer> countT = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char charS = s.charAt(i);
            char charT = t.charAt(i);

            countS.put(charS, countS.getOrDefault(charS, 0) + 1);
            countT.put(charT, countT.getOrDefault(charT, 0) + 1);
        }

        return countS.equals(countT);
    }

    public static boolean isAnagramOpt(String s, String t) {
        if (s.length() != t.length())
            return false;

        int map[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            map[s.charAt(i) - 'a']++;
            map[t.charAt(i) - 'a']--;
        }
        for (int m : map) {
            if (m != 0)
                return false;
        }

        return true;
    }

    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hs = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            hs.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (hs.containsKey(diff) && hs.get(diff) != i) {
                return new int[] { i, hs.get(diff) };
            }
        }
        return new int[0];
    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, Integer> hs = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String s = strs[i];
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            s = new String(chars);

            if (!hs.containsKey(s)) {
                hs.put(s, result.size());
                result.add(new ArrayList<>());
            }
            result.get(hs.get(s)).add(strs[i]);
        }

        return result;
    }

    static class Compare implements Comparator<int[]> {
        public int compare(int p1[], int p2[]) {
            return Integer.compare(p1[0], p2[0]);
        }
    }

    public static int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hs = new HashMap<>();
        for (int val : nums) {
            hs.put(val, hs.getOrDefault(val, 0) + 1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(new Compare());
        for (Map.Entry<Integer, Integer> entry : hs.entrySet()) {
            pq.offer(new int[] { entry.getValue(), entry.getKey() });
            if (pq.size() > k) {
                pq.poll();
            }
        }

        int list[] = new int[k];
        for (int i = 0; i < k; i++) {
            list[i] = pq.poll()[1];
        }

        return list;
    }

    public static String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    public static List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0, j = 0;
        while (i < str.length()) {
            j = i;
            while (str.charAt(j) != '#') {
                j++;
            }
            int size = Integer.parseInt(str.substring(i, j));
            i = j + 1;
            j = j + size + 1;
            list.add(str.substring(i, j));
            i = j;
        }
        return list;
    }

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int prefix[] = new int[n];
        int sufix[] = new int[n];
        int ans[] = new int[n];

        prefix[0] = 1;
        sufix[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }
        for (int i = n - 2; i >= 0; i--) {
            sufix[i] = sufix[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            ans[i] = prefix[i] * sufix[i];
        }
        return ans;
    }

    public static boolean isValidSudoku(char[][] board) {
        for (int row = 0; row < 9; row++) {
            boolean[] seen = new boolean[9];
            for (int col = 0; col < 9; col++) {
                char c = board[row][col];
                if (c != '.') {
                    int idx = c - '1';
                    if (seen[idx])
                        return false;
                    seen[idx] = true;
                }
            }
        }

        // check columns
        for (int col = 0; col < 9; col++) {
            boolean[] seen = new boolean[9];
            for (int row = 0; row < 9; row++) {
                char c = board[row][col];
                if (c != '.') {
                    int idx = c - '1';
                    if (seen[idx])
                        return false;
                    seen[idx] = true;
                }
            }
        }

        // check 3x3 subgrids
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                boolean[] seen = new boolean[9];
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        char c = board[boxRow * 3 + i][boxCol * 3 + j];
                        if (c != '.') {
                            int idx = c - '1';
                            if (seen[idx])
                                return false;
                            seen[idx] = true;
                        }
                    }
                }
            }
        }

        return true;
    }

    public static int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        HashSet<Integer> set = new HashSet<>();
        for (int val : nums) {
            set.add(val);
        }
        int maxAns = 0;
        System.out.println(set);

        for (int val : set) {
            if (!set.contains(val - 1)) {
                int currAns = 1;
                int currNum = val;

                while (set.contains(currNum + 1)) {
                    currAns++;
                    currNum++;
                }

                maxAns = Math.max(currAns, maxAns);
            }
        }

        return maxAns;
    }

    public static void main(String args[]) {

        // Conatines Duplicate
        // int nums[] = {1,2,3,3};
        // System.out.println(hasDuplicate(nums));

        // Valid Anagram
        // String s = "racecar", t = "carrace";
        // System.out.println(isAnagramOpt(s, t));

        // Two Sum
        // int nums[] = { 3, 4, 5, 6 }, target = 7;
        // int ans[] = twoSum(nums, target);
        // printArr(ans);

        // Group Anagram
        // String strs[] = { "act", "pots", "tops", "cat", "stop", "hat" };
        // System.out.println(groupAnagrams(strs));

        // Top K Frequent Elements
        // int nums[] = {1,1,1,2,2,3}, k = 2;
        // int ans[] = topKFrequent(nums, k);
        // printArr(ans);

        // Encode & Decode String
        List<String> strs = new ArrayList<>();
        strs.add("neet");
        strs.add("code");
        strs.add("love");
        strs.add("you");
        String encoded = encode(strs);
        System.out.println(encoded);
        System.out.println(decode(encoded));

        // Product of Array Except Self
        // int nums[] = { 1, 2, 4, 6 };
        // int ans[] = productExceptSelf(nums);
        // printArr(ans);

        // Valid Sudoku
        // char[][] board = { { '.', '8', '7', '6', '5', '4', '3', '2', '1' },
        // { '2', '.', '.', '.', '.', '.', '.', '.', '.' },
        // { '3', '.', '.', '.', '.', '.', '.', '.', '.' },
        // { '4', '.', '.', '.', '.', '.', '.', '.', '.' },
        // { '5', '.', '.', '.', '.', '.', '.', '.', '.' },
        // { '6', '.', '.', '.', '.', '.', '.', '.', '.' },
        // { '7', '.', '.', '.', '.', '.', '.', '.', '.' },
        // { '8', '.', '.', '.', '.', '.', '.', '.', '.' },
        // { '9', '.', '.', '.', '.', '.', '.', '.', '.' } };
        // System.out.println(isValidSudoku(board));

        // Longest Consecutive Subsequence
        // int nums[] = { 2, 20, 4, 10, 3, 4, 5 };
        // System.out.println(longestConsecutive(nums));
    }
}