package Firstlecture;
import java.util.Scanner;



public class temperature {
 public static void main() {
     Scanner in= new Scanner(System.in);
     System.out.println("Enter temperature in degree celsious:");
     float tempc= in.nextFloat();//HERE WE USED IN INSTEAD OF INPUT BUT WE HAVE T USE IT TOO IN SCANNER CLASS
     float tempF=(tempc*9/5)+32;
     System.out.println(tempF);



}}
