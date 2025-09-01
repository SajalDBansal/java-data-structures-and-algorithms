import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class JavaTopic {

    static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }

        HashMap<Character, Integer> hm1 = new HashMap<>();
        HashMap<Character, Integer> hm2 = new HashMap<>();
        for (int i = 0; i < a.length(); i++) {
            hm1.put(a.charAt(i), hm1.getOrDefault(a.charAt(i), 0) + 1);
            hm2.put(b.charAt(i), hm2.getOrDefault(b.charAt(i), 0) + 1);
        }
        return hm1.equals(hm2);
        // Complete the function
    }

    // public class UsernameValidator {
    // public static final String regularExpression =
    // "^[a-zA-Z][a-zA-Z0-9_]{7,29}$";
    // }

    public static boolean canWin(int leap, int[] game) {
        // Return true if you can win the game; otherwise, return false.
        return canWinHelper(leap, game, new boolean[game.length], 0);

    }

    public static boolean canWinHelper(int leap, int[] game, boolean visited[], int pos) {
        // Return true if you can win the game; otherwise, return false.
        if (pos >= game.length)
            return true;
        if (pos < 0 || game[pos] != 0 || visited[pos])
            return false;

        visited[pos] = true;

        return canWinHelper(leap, game, visited, pos - 1) ||
                canWinHelper(leap, game, visited, pos + 1) ||
                canWinHelper(leap, game, visited, pos + leap);

    }

    public static void main(String[] args) {

        // Welcome to Java
        // System.out.println("Hello, World.");
        // System.out.println("Hello, Java.");

        // Java stdin and stdout - 1
        // Scanner scan = new Scanner(System.in);
        // int a = scan.nextInt();
        // int b = scan.nextInt();
        // int c = scan.nextInt();
        // System.out.println(a);
        // System.out.println(b);
        // System.out.println(c);
        // scan.close();

        // Java If Else
        // int N = scanner.nextInt();
        // scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");
        // if(N %2 == 0){
        // if(N >= 2 && N<=5){
        // System.out.println("Not Weird");
        // }else if(N >= 6 && N<= 20){
        // System.out.println("Weird");
        // }else{
        // System.out.println("Not Weird");
        // }
        // }else{
        // System.out.println("Weird");
        // }
        // scanner.close();

        // Java stdin and stdout
        // Scanner scan = new Scanner(System.in);
        // int i = scan.nextInt();
        // double d = scan.nextDouble();
        // scan.nextLine();
        // String s = scan.nextLine();
        // System.out.println("String: " + s);
        // System.out.println("Double: " + d);
        // System.out.println("Int: " + i);
        // scan.close();

        // java Output Format
        // Scanner sc = new Scanner(System.in);
        // System.out.println("================================");
        // for (int i = 0; i < 3; i++) {
        // String s1 = sc.next();
        // int x = sc.nextInt();
        // // Complete this line
        // System.out.print(s1);
        // for (int j = 0; j < 15 - s1.length(); j++) {
        // System.out.print(" ");
        // }
        // if (x < 10) {
        // System.out.println("00" + x);
        // } else if (x >= 10 && x < 100) {
        // System.out.println("0" + x);
        // } else {
        // System.out.println(x);
        // }
        // }
        // System.out.println("================================");

        // Java Loop i
        // for(int i = 1; i<=10;i++){
        // System.out.println(N + " x " + i + " = " + N*i );
        // }

        // Java Loops
        // int base = a;
        // for (int j = 0; j < n; j++) {
        // base += Math.pow(2, j) * b;
        // System.out.print(base + " ");
        // }
        // System.out.println();

        // Java Data Types
        // Scanner sc = new Scanner(System.in);
        // int N = sc.nextInt();
        // for(int i = 0; i < N; i++){
        // try{
        // long t = sc.nextLong();
        // System.out.println(t + " can be fitted in:");
        // if(t >= -128 && t <= 127 ) System.out.println("* byte");
        // if(t >= -32768 && t <= 32767 ) System.out.println("* short");
        // if(t >= -2147483648 && t <= 2147483647 ) System.out.println("* int");
        // System.out.println("* long");
        // }catch(Exception e){
        // System.out.println(sc.next() + " can't be fitted anywhere.");
        // }
        // }
        // sc.close();

        // Java End of File
        // Scanner sc = new Scanner(System.in);
        // int i = 1;
        // while(sc.hasNext()){
        // String str = sc.nextLine();
        // System.out.println(i+ " " + str);
        // i++;
        // }
        // sc.close();

        // Java Data And Time
        // Calendar cal = Calendar.getInstance();
        // cal.set(year, month - 1, day);
        // int weekDay = cal.get(Calendar.DAY_OF_WEEK);
        // String weekArr[] = { "SUNDAY", "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
        // "FRIDAY", "SATURDAY" };
        // return weekArr[weekDay - 1];

        // Java Currency Formatter
        // Scanner sc = new Scanner(System.in);
        // float value = sc.nextFloat();
        // sc.close();
        // NumberFormat usF = NumberFormat.getCurrencyInstance(Locale.US);
        // NumberFormat indianF = NumberFormat.getCurrencyInstance(new
        // Locale("en","in"));
        // NumberFormat chinaF = NumberFormat.getCurrencyInstance(Locale.CHINA);
        // NumberFormat franceF = NumberFormat.getCurrencyInstance(Locale.FRANCE);
        // String indianValue = indianF.format(value).substring(1);
        // String chinaValue = chinaF.format(value).substring(1);
        // System.out.println("US: " + usF.format(value));
        // System.out.println("India: " + "Rs."+indianValue);
        // System.out.println("China: " + "\uFFE5"+chinaValue);
        // System.out.println("France: " + franceF.format(value));

        // Java String Introduction
        // Scanner sc = new Scanner(System.in);
        // String A = sc.next();
        // String B = sc.next();
        // System.out.println(A.length() + B.length());
        // System.out.println(A.compareTo(B) > 0 ? "Yes" : "No");
        // String newA = A.substring(0,1).toUpperCase()+A.substring(1);
        // String newB = B.substring(0,1).toUpperCase()+B.substring(1);
        // System.out.println(newA + " " + newB);
        // sc.close();

        // Java Substring
        // Scanner in = new Scanner(System.in);
        // String S = in.next();
        // int start = in.nextInt();
        // int end = in.nextInt();
        // System.out.println(S.substring(start, end));
        // in.close();

        // Java String Compare
        // String smallest = "";
        // String largest = "";
        // String s = "helloworld";
        // int k = 30;
        // for(int i = 0; i<s.length() && i+k <= s.length();i++){
        // String sub = s.substring(i, i+k);
        // largest = largest.compareTo(sub) > 0 ? largest : sub;
        // smallest = smallest.compareTo(sub) < 0 ? smallest.length() == 0 ? sub :
        // smallest : sub;
        // }
        // System.out.println(largest);
        // System.out.println(smallest);

        // Java String Reverse
        // Scanner sc = new Scanner(System.in);
        // String A = sc.next();
        // boolean isPalindrome = true;
        // int n = A.length();
        // for (int i = 0; i < n / 2; i++) {
        // if (A.charAt(i) != A.charAt(n - i - 1)) {
        // isPalindrome = false;
        // }
        // }
        // System.out.println(isPalindrome ? "Yes" : "No");
        // sc.close();

        // Java String Tokens
        // Scanner sc = new Scanner(System.in);
        // String s = sc.nextLine();
        // s = s.strip();
        // if (s.length() == 0) {
        // System.out.println("0");
        // } else {
        // String output[] = s.split("[^a-zA-Z0-9]+");
        // System.out.println(output.length);
        // for (String out : output) {
        // System.out.println(out);
        // }
        // }
        // sc.close();

        // Pattern Syntax Checker
        // Scanner in = new Scanner(System.in);
        // int testCases = Integer.parseInt(in.nextLine());
        // while (testCases > 0) {
        // String pattern = in.nextLine();
        // // Write your code
        // try {
        // Pattern isValid = Pattern.compile(pattern);
        // System.out.println("Valid");
        // } catch (Exception e) {
        // System.out.println("Invalid");
        // }
        // testCases--;
        // }

        // Valid Username Checker
        // Scanner sc = new Scanner(System.in);
        // int N = Integer.parseInt(sc.nextLine());
        // while (N-- != 0) {
        // String username = sc.nextLine();
        // if (username.matches(UsernameValidator.regularExpression)) {
        // System.out.println("Valid");
        // } else {
        // System.out.println("Invalid");
        // }
        // }
        // sc.close();

        // Tag Content Extractor
        // Scanner in = new Scanner(System.in);
        // int testCases = Integer.parseInt(in.nextLine());
        // Pattern pattern = Pattern.compile("<(.+?)>([^<>]+)</\\1>");
        // while (testCases > 0) {
        // String line = in.nextLine();
        // Matcher matcher = pattern.matcher(line);
        // boolean found = false;
        // // Write your code here
        // while (matcher.find()) {
        // System.out.println(matcher.group(2));
        // found = true;
        // }
        // if (!found) {
        // System.out.println("None");
        // }
        // testCases--;
        // }
        // in.close();

        // Simple Additon Varargs
        // Scanner sc = new Scanner(System.in);
        // int n1 = sc.nextInt();
        // int n2 = sc.nextInt();
        // int n3 = sc.nextInt();
        // int n4 = sc.nextInt();
        // int n5 = sc.nextInt();
        // int n6 = sc.nextInt();
        // Add ob = new Add();
        // ob.add(n1, n2);
        // ob.add(n1, n2, n3);
        // ob.add(n1, n2, n3, n4, n5);
        // ob.add(n1, n2, n3, n4, n5, n6);
        // sc.close();

        // Java Reflection Attributes
        // Class student = Student.class;
        // Method[] methods = student.getDeclaredMethods();
        // ArrayList<String> methodList = new ArrayList<>();
        // for (Method method : methods) {
        // methodList.add(method.getName());
        // }
        // Collections.sort(methodList);
        // for (String name : methodList) {
        // System.out.println(name);
        // }

        // Java 2D Array
        // Scanner sc = new Scanner(System.in);
        // List<List<Integer>> arr = new ArrayList<>();
        // for (int i = 0; i < 6; i++) {
        // List<Integer> a = new ArrayList<>();
        // for (int j = 0; j < 6; j++) {
        // a.add(sc.nextInt());
        // }
        // arr.add(a);
        // }
        // int maxSum = Integer.MIN_VALUE;
        // for (int i = 0; i <= 3; i++) {
        // for (int j = 0; j <= 3; j++) {
        // int row = i;
        // int col = j;
        // int currSum = 0;
        // for (int k = row; k < row + 3; k++) {
        // for (int l = col; l < col + 3; l++) {
        // if (!(k == row + 1 && (l == col || l == col + 2))) {
        // currSum += arr.get(k).get(l);
        // }
        // }
        // }
        // maxSum = Math.max(maxSum, currSum);
        // }
        // }
        // System.out.println(maxSum);
        // sc.close();

        // Java Negative Subarray
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int a[] = new int[n];
        // for (int i = 0; i < n; i++) {
        // a[i] = sc.nextInt();
        // }
        // int count = 0;
        // for (int i = 0; i < n; i++) {
        // int currSum = 0;
        // for (int j = i; j < n; j++) {
        // currSum += a[j];
        // if (currSum < 0) {
        // count++;
        // }
        // }
        // }
        // System.out.println(count);
        // sc.close();

        // Java ArrayList
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // List<List<Integer>> arr = new ArrayList<>();
        // for (int i = 0; i < n; i++) {
        // int d = sc.nextInt();
        // List<Integer> a = new ArrayList<>();
        // for (int j = 0; j < d; j++) {
        // a.add(sc.nextInt());
        // }
        // arr.add(a);
        // }
        // n = sc.nextInt();
        // for (int i = 0; i < n; i++) {
        // int x = sc.nextInt();
        // int y = sc.nextInt();
        // try {
        // System.out.println(arr.get(x - 1).get(y - 1));
        // } catch (Exception e) {
        // System.out.println("ERROR!");
        // }
        // }
        // sc.close();

        // Java 1D Array
        // Scanner scan = new Scanner(System.in);
        // int q = scan.nextInt();
        // while (q-- > 0) {
        // int n = scan.nextInt();
        // int leap = scan.nextInt();
        // int[] game = new int[n];
        // for (int i = 0; i < n; i++) {
        // game[i] = scan.nextInt();
        // }
        // System.out.println((canWin(leap, game)) ? "YES" : "NO");
        // }
        // scan.close();

        // Java List
        // Scanner sc = new Scanner(System.in);
        // List<Integer> list = new ArrayList<>();
        // int n = sc.nextInt();
        // for (int i = 0; i < n; i++) {
        // list.add(sc.nextInt());
        // }
        // n = sc.nextInt();
        // for (int i = 0; i < n; i++) {
        // String q = sc.next();
        // if (q.equals("Insert")) {
        // int val = sc.nextInt();
        // int idx = sc.nextInt();
        // list.add(val, idx);
        // }
        // if (q.equals("Delete")) {
        // int idx = sc.nextInt();
        // list.remove(idx);
        // }
        // }
        // for (int val : list) {
        // System.out.print(val + " ");
        // }
        // sc.close();

        // Phone Book
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // sc.nextLine();
        // HashMap<String, Integer> book = new HashMap<>();
        // for (int i = 0; i < n; i++) {
        // String name = sc.nextLine();
        // int number = sc.nextInt();
        // sc.nextLine();
        // book.put(name, number);
        // }
        // System.out.println(book);
        // while (sc.hasNext()) {
        // String name = sc.nextLine();
        // if (book.containsKey(name)) {
        // System.out.println(name + "=" + book.get(name));
        // } else {
        // System.out.println("Not found");
        // }
        // }
        // sc.close();

    }

}

class Add {
    public void add(int a, int b) {
        System.out.println(a + "+" + b + "=" + (a + b));
    }

    public void add(int a, int b, int c) {
        System.out.println(a + "+" + b + "+" + c + "=" + (a + b + c));
    }

    public void add(int a, int b, int c, int d, int e) {
        System.out.println(a + "+" + b + "+" + c + "+" + d + "+" + e + "=" + (a + b + c + d + e));
    }

    public void add(int a, int b, int c, int d, int e, int f) {
        System.out.println(a + "+" + b + "+" + c + "+" + d + "+" + e + "+" + f + "=" + (a + b + c + d + e + f));
    }
}

class Student {
    private String name;
    private String id;
    private String email;

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}