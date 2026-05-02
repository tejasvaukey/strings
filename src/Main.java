public class Main {
    static void printSubstrings(String a){
        for (int i = 0; i <= a.length(); i++) {
            for (int j = i+1; j <= 4; j++) {
                System.out.print(a.substring(i,j) +" ");
            }
        }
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

    }

}