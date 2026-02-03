package switchcase;
import java.util.Scanner;
public class switchFruit {
    static void main() {
        Scanner in= new Scanner(System.in);
        String fruit= in.next().trim();
        switch (fruit){
            case "Mango":
                System.out.println("King of fruits");
                break;

            case "Apple":
                System.out.println("A sweet red fruit");
                break;

            case"Orange" :
                System.out.println("A juicy fruit");
                break;
            case"Grapes" :
                System.out.println("Small juicy fruit");
                break;
                      default:
                System.out.println("Please enter a valid fruit");


//if a break is not now a encountered case then further cases will be executed
//untill next break is encountered


        }
    }
}
