//I understand pass by value and reference semantics from tests.
import java.util.*;

public class Reference_Practice {
    public static void main(String[] args) {

        int[] data = {1, 2, 3};
        System.out.println("original data: " + Arrays.toString(data));
        increase(data);
        System.out.println("data after calling increase: " + Arrays.toString(data));

        double[][] temps = new double[3][5];
        for (int i = 0; i < temps.length; i++) {
            for (int j = 0; j < temps[i].length; j++){
                System.out.println(temps[i][j]);
            }
        }
        System.out.println(Arrays.deepToString(temps));
//unsure how this should properly print out



    }

    public static void increase(int[] numbers) {
        int Game = numbers[0];
        numbers[0] = numbers[numbers.length - 1];
        numbers[numbers.length - 1] = Game;
       // for(int i = 0; i < numbers.length; i++) {
        //    numbers[i] = numbers[i] + 1;
        }
    }
