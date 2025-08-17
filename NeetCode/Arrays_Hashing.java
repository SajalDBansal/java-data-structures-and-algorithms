import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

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

        // Encode & Decode String

        // Product of Array Except Self

        // Valid Sudoku

        // Longest Consecutive Subsequence
    }
}