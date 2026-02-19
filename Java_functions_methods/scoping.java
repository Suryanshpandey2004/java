package Java_functions_methods;

public class scoping {
    static void main(String[] args) {
        int a=10;
        int b=20;
        {
            // int a=78; is we do this will give error
            a=78;//but we can modify it here:reassigning to another value
int c=56;//here we defined it inside block so we can not use it outside
           //block scope-- //value initialized in the block will be used inside  the block
        }
       // System.out.println(c);//here its error as we are printing c which is not declared c outside the block

      //  System.out.println(num);//here num is not declared in function scope so it is not in this function
    }//   block scope

    //similarly a loop variable can not be accsed outside






    static void random(){
       // a=10//here it will give error as a is not declared here in the scope of this variable
int num=10;
int a=600;//we can define 'a' here with another value which is only for the scope of this function
    }//this is called function scope
}
