
/*
This program prompts the user to enter several numbers,
stores the numbers into an array,
then prints the numbers in forwards and backwards order.

Expected example output:

How many numbers will you enter? 4
Type a number: 12
Type a number: 8
Type a number: -2
Type a number: 39

Your numbers in forward order:
12
8
-2
39

Your numbers in backward order:
39
-2
8
12
*/


import java.util.*;

public class PromptNumbers {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.print("How many numbers will you enter? ");
        int count = console.nextInt();
        int[] data = new int[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Type a number: ");
            data[i] = console.nextInt();

            // your code goes here; store the numbers

        }

        System.out.println();
        System.out.println("Your numbers in forward order:");

        for (int i = 0; i < count; i++) {
            System.out.println(data[i]);
            // your code goes here; print the numbers in forward order

        }

        System.out.println();
        System.out.println("Your numbers in backward order:");
        for (int i = count; i > 0; i--) {
            System.out.println(data[i - 1]);
            // your code goes here; print the numbers backwards
        }

int x = 1;
        int[] data2 = new int[5];
        for (int i = 0; i < data.length; i++) {
            if (data[i] % 2 == 0) {
if(x == 1){
    data2[0] = data[i];
    x = 2;
}
if(x == 2){
    data2[1] = data[i];
    x = 3;
}
                if(x == 3){
                    data2[2] = data[i];
                    x = 4;
                }
                if(x == 4){
                    data2[3] = data[i];
                    x = 5;
                }
                if(x == 5){
                    data2[4] = data[i];
                    x = 6;
                }
System.out.println(Arrays.toString(data2));




            }

        }
    }

}
