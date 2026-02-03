package Loopsandconditional;
import java.util.Scanner;
public class casecheckalphabet {
    static void main() {
        String word="hello";
//        System.out.println(word.charAt(1));//this print the 1st character in the given (word)string
        Scanner in=new Scanner(System.in);
        char ch=in.next().trim().charAt(0);//trim() removes the extra space
       if (ch>='a'&& ch<='z'){
        System.out.println("lowercase");}
       else if(ch>='A'&& ch<='Z')
       {System.out.println("uppercase");}

    }
}
