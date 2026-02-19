package Java_functions_methods;

public class shadowing {
    static int x=90;//since we have to use it inside main so we have make it static
    //also, x is available to all functions
    //but in line 10 'x' is declared again so lower level of scope of x is overrriding upperlevel so it is hided or shadowed for that particular block
    public static void main(String[] args) {
        System.out.println(x);//this will prit the value of calss variable x as x is not yet defined in this block
        //if we declace x again then
int x=40;//the class variable is shadowed by this
        //scope will begin when value is initialized
       // int x;
      System.out.println(x);//will print 40
       // System.out.println(x);//this will give error as x in only declared not initialized
       // x=40;
        fun();


    }
    static void fun(){
        System.out.println(x);//will print 90
    }
}
