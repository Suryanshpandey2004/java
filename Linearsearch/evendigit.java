package Linearsearch;

public class evendigit {//find number of numbers with even number of digits

    static void main(String[] args) {

        int[] arr = {2783, 74, 564, 53, 2, 3, 44, 47, 73};
        int count = even(arr);
        System.out.println(count);

    }

    static int even(int[] arr) {
        int numberofdigits = 0;
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];

            int cou = 0;

            while (num > 0) {
                cou++;//we can optimize by using log(num)+1 instead of while loop
                num = num / 10;
            }
            if (cou % 2 == 0)
                numberofdigits++;

        }
        return numberofdigits;
    }

}
