public class Main {
    static void printSubstrings(String a){
        for (int i = 0; i <= a.length(); i++) {
            for (int j = i+1; j <= 4; j++) {
                System.out.print(a.substring(i,j) +" ");
            }
        }
    }
    static void toggleCase(StringBuilder str2){
        for (int i = 0; i < str2.length(); i++) {
            boolean flag = true; // capital
            char ch = str2.charAt(i);
            if (ch == ' ') continue;;
            int ascii = (int)ch;
            if(ascii >= 97) flag = false;
            if(flag == true){
                ascii += 32;
                char dh = (char)ascii;
                str2.setCharAt(i, dh);
            }
            else{
                ascii -= 32;
                char dh = (char)ascii;
                str2.setCharAt(i, dh);
            }
        }
    }
    static void palindromeString(String str){
        StringBuilder gtr = new StringBuilder(str);
        gtr.reverse();
        String s = gtr+"";
        if(str.equals(s)) System.out.println("yes");
        else System.out.println("no");
    }
    static boolean palindrome(String str){
        int i=0, j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                System.out.println("no"); return false;
            }
            i++; j--;
        }
        System.out.println("yes"); return true;
    }
    static void countPalSub(String a){
        int count = 0;
        for (int i = 0; i <= a.length(); i++) {
            for (int j = i+1; j <= 4; j++) {
                if(palindrome(a.substring(i,j))) {
                    System.out.print(a.substring(i, j) + " ");
                    count++;
                }
            }
        }
        System.out.println(count +" palindrome substrings");
    }
    static void reverseWords(String s){
        String ans = "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch != ' ') sb.append(ch);
            else {
                sb.reverse();
                ans += sb;
                ans += " ";
                sb = new StringBuilder();
            }
        }
        sb.reverse();
        ans += sb;
        System.out.println(ans);
    }
    static void compressString(String s){
        String ans = " " + s.charAt(0);
        int count = 1;
        for (int i = 1; i < s.length(); i++) {
            char curr = s.charAt(i);
            char prev = s.charAt(i-1);
            if(curr == prev) count++;
            else {
                if(count>1) ans += count;
                count = 1;
                ans += curr;
            }
        }
        ans += count;
        System.out.println(ans);
    }
    static void main(String[] args) {
        String a = "abcd";
        String b = "abcd"; // interning
        String c = new String("abcd"); // to avoid interning

//      System.out.println(a.equals(c));
        StringBuilder str = new StringBuilder("hello");
        str.append("world");
        str.append(true);
        str.setCharAt(0,'m');
        str.insert(2,'y');
        System.out.println(str);
        str.deleteCharAt(3);

        StringBuilder str2 = new StringBuilder("vividh");
        str2.delete(2,4);
        str2.reverse();
        
        //toggle letter case


    }

}