import java.util.*;

public class JavaTopic {

    static boolean isAnagram(String a, String b) {
        if(a.length() != b.length()){
            return false;
        }

        HashMap<Character, Integer> hm1 = new HashMap<>();
        HashMap<Character, Integer> hm2 = new HashMap<>();
        for(int i = 0; i<a.length();i++){
            hm1.put(a.charAt(i), hm1.getOrDefault(a.charAt(i), 0)+1);
            hm2.put(b.charAt(i), hm2.getOrDefault(b.charAt(i), 0)+1);
        }
        return hm1.equals(hm2);
        // Complete the function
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
        //     if (A.charAt(i) != A.charAt(n - i - 1)) {
        //         isPalindrome = false;
        //     }
        // }
        // System.out.println(isPalindrome ? "Yes" : "No");
        // sc.close();

    }
}
