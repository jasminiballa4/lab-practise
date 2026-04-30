import java.util.Scanner;
public class week9and10 {
	    public static int[] findAllIndexes(String text, char ch) {
	        int count = 0;
	        for (int i = 0; i < text.length(); i++) {
	            if (text.charAt(i) == ch) count++;
	        }
	        int[] indexes = new int[count];
	        int j = 0;
	        for (int i = 0; i < text.length(); i++) {
	            if (text.charAt(i) == ch) {
	                indexes[j++] = i;
	            }
	        }
	        return indexes;
	    }

	    public static boolean compareStrings(String a, String b) {
	        if (a.length() != b.length()) return false;
	        for (int i = 0; i < a.length(); i++) {
	            if (a.charAt(i) != b.charAt(i)) return false;
	        }
	        return true;
	    }

	    public static String substringCustom(String text, int start, int end) {
	        String result = "";
	        for (int i = start; i < end; i++) {
	            result += text.charAt(i);
	        }
	        return result;
	    }

	    public static char[] getChars(String text) {
	        char[] arr = new char[text.length()];
	        for (int i = 0; i < text.length(); i++) {
	            arr[i] = text.charAt(i);
	        }
	        return arr;
	    }

	    public static boolean compareCharArrays(char[] a, char[] b) {
	        if (a.length != b.length) return false;
	        for (int i = 0; i < a.length; i++) {
	            if (a[i] != b[i]) return false;
	        }
	        return true;
	    }

	    public static void nullPointerGenerate() {
	        String text = null;
	        text.length();
	    }

	    public static void nullPointerHandle() {
	        try {
	            String text = null;
	            text.length();
	        } catch (NullPointerException e) {
	            System.out.println("NullPointerException handled");
	        }
	    }

	    public static void stringIndexGenerate(String text) {
	        System.out.println(text.charAt(text.length()));
	    }

	    public static void stringIndexHandle(String text) {
	        try {
	            System.out.println(text.charAt(text.length()));
	        } catch (StringIndexOutOfBoundsException e) {
	            System.out.println("StringIndexOutOfBoundsException handled");
	        }
	    }

	    public static void illegalArgGenerate(String text) {
	        text.substring(5, 2);
	    }

	    public static void illegalArgHandle(String text) {
	        try {
	            text.substring(5, 2);
	        } catch (Exception e) {
	            System.out.println("IllegalArgumentException handled");
	        }
	    }

	    public static void numberFormatGenerate(String text) {
	        Integer.parseInt(text);
	    }

	    public static void numberFormatHandle(String text) {
	        try {
	            Integer.parseInt(text);
	        } catch (Exception e) {
	            System.out.println("NumberFormatException handled");
	        }
	    }

	    public static void arrayIndexGenerate(String[] arr) {
	        System.out.println(arr[arr.length]);
	    }

	    public static void arrayIndexHandle(String[] arr) {
	        try {
	            System.out.println(arr[arr.length]);
	        } catch (Exception e) {
	            System.out.println("ArrayIndexOutOfBoundsException handled");
	        }
	    }

	    public static String toUpperCustom(String text) {
	        String result = "";
	        for (int i = 0; i < text.length(); i++) {
	            char ch = text.charAt(i);
	            if (ch >= 'a' && ch <= 'z') ch = (char)(ch - 32);
	            result += ch;
	        }
	        return result;
	    }

	    public static String toLowerCustom(String text) {
	        String result = "";
	        for (int i = 0; i < text.length(); i++) {
	            char ch = text.charAt(i);
	            if (ch >= 'A' && ch <= 'Z') ch = (char)(ch + 32);
	            result += ch;
	        }
	        return result;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String text = sc.nextLine();
	        char ch = sc.next().charAt(0);

	        int[] indexes = findAllIndexes(text, ch);
	        for (int i : indexes) System.out.print(i + " ");
	        System.out.println();

	        String a = sc.next();
	        String b = sc.next();
	        System.out.println(compareStrings(a, b));
	        System.out.println(a.equals(b));

	        int start = sc.nextInt();
	        int end = sc.nextInt();
	        String sub1 = substringCustom(text, start, end);
	        String sub2 = text.substring(start, end);
	        System.out.println(compareStrings(sub1, sub2));

	        char[] arr1 = getChars(text);
	        char[] arr2 = text.toCharArray();
	        System.out.println(compareCharArrays(arr1, arr2));

	        nullPointerHandle();
	        stringIndexHandle(text);
	        illegalArgHandle(text);
	        numberFormatHandle(text);

	        String[] names = {"A", "B"};
	        arrayIndexHandle(names);

	        String upper1 = toUpperCustom(text);
	        String upper2 = text.toUpperCase();
	        System.out.println(compareStrings(upper1, upper2));

	        String lower1 = toLowerCustom(text);
	        String lower2 = text.toLowerCase();
	        System.out.println(compareStrings(lower1, lower2));

	        sc.close();
	    }
	}

}
