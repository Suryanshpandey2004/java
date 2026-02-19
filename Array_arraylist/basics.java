package Array_arraylist;

public class basics {
    static void main(String[] args) {
//        //Question: Store roll number
//        int a=2;
//        //question 2: store name
//        String name="Suryansh"
        //suppose we have to store 5 roll no and 5 names then we would use arrays
   //syntax:
    //datatype[] variablename=new datatype [size]
        //to store 5 roll no
        //int[] rollno= new int[5]; if we break it into steps:
        int [] rollno;//this is declaration of array:rollno is getting defined in the stack
        rollno=new int[5];//initialization    //actually here object is being ceated in heap memory and rollno
        //or we can directy write values like:
       int [] rollnos={34,55,33,34,45};
        System.out.println(rollnos[4]);//45
        System.out.println(rollno[1]);//will show 0 as it is empty
        String[] arr=new String[5];
        System.out.println(arr[2]);//it will show null as it is empty//null is a special literal it can be assgned to any reference variables
        //any refence variable (not for primitives ) which is noy assigned to anthing is null




    }
}
