package Linearsearch;

import com.sun.source.tree.BreakTree;

public class string {
    public static void main(String[] args) {
        String name="Suryansh";
        char target='u';
        System.out.println(search(name,target));
    }
    static boolean search(String str,char ch){
        for (int i=0;i<str.length();i++)
            if (str.charAt(i)==ch)
                return true;

    return false;}
}
