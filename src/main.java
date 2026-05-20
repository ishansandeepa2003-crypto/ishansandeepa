public class main {
    public static void main(String args[]) {
        int str = 57693;

        str = reverse(str);
        System.out.println(str);
    }

    public static String reverse(String str) {
        Stack s1 = new Stack(30);
        char[] chars = str.toCharArray();
        for (char c : chars) {
            s1.push(c);
        }

        for(int i=0 ; i<str.length(); i++){
            chars[i]=(char)s1.pop();
        }
        return new String(chars);

    }

}