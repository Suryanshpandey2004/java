package switchcase;

import java.lang.runtime.SwitchBootstraps;
import java.util.Scanner;

public class nestedswitch {
    static void main(String[] args) {
        Scanner inp= new Scanner(System.in);
        int emloyeeid= inp.nextInt();
        String department= inp.next();
        switch (emloyeeid){
            case 1:
                System.out.println("Suryansh");
                break;
            case 2:
                System.out.println("Kunal");
                break;
            case 3:
                System.out.println("Emp number 3");
                switch (department){
                    case "IT":
                        System.out.println("IT department");
                        break;
                    case"Management":
                        System.out.println("Management department");
                        break;
                    default:
                        System.out.println("no department");
                        break;}
                break;

            default  :
                System.out.println("Enter correct id");

        }


    }
}
