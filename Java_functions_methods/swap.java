package Java_functions_methods;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import javax.xml.transform.Source;

public class swap   {
    static void main(String[] args) {
        int a=10;
        int b=20;
        //swap code
//        int temp=a;
//        a=b;
//        b=temp;
//        System.out.println("The value of a now is "+a+" and the value of b now is "+b);
//now lets try to do it with funcions
         String after_swap =swap(a,b);
        System.out.println(after_swap);

    }
    static String swap(int value1, int value2){
        int temp=value1;
        value1=value2;
        value2=temp;
       String output="The value of a now is "+value1+" and the value of b now is "+value2;
        return output;



    }
}
