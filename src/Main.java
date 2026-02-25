import java.util.Arrays;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        System.out.println("\nЗадача 1");
        int[] inputArray1 = {6000, 5500, 6500, 5000, 7201};
        double[] outputArray1 = new double[4];
        System.out.println("Все выплаты: ");
        for (int j : inputArray1) {
            System.out.println(j);
        }
        //сумма элементов
        double sum = 0;
        for (int j : inputArray1) {
            sum = sum + j;
        }
        //min и max элемент
        int min = inputArray1[0];
        for (int x : inputArray1) {
            if (min > x) {
                min = x;
            }
        }
        int max = inputArray1[0];
        for (int y : inputArray1) {
            if (max < y) {
                max = y;
            }
        }
        //среднее значение
        double average = sum / inputArray1.length;
        System.out.println("sum = " + sum);
        System.out.println("min = " + min);
        System.out.println("max = " + max);
        System.out.println("average = " + average);
        outputArray1[0] = sum;
        outputArray1[1] = min;
        outputArray1[2] = max;
        outputArray1[3] = average;
        System.out.print("\nМассив outputArray1:");
        System.out.println("\n" + Arrays.toString(outputArray1));

        System.out.print("\nЗадача 2");
        int inputArray2[] = {5600, 5200, 6000, 7000, 6500};
        float[] outputArray2 = new float[5];
        IntStream.range(0, inputArray2.length).forEach(i -> outputArray2[i] = (inputArray2[i] / 100) * 13);
        System.out.print("\nМассив inputArray2:");
        System.out.print("\n" + Arrays.toString(inputArray2));
        System.out.print("\nМассив outputArray2:");
        System.out.println("\n" + Arrays.toString(outputArray2));

        System.out.print("\nЗадача 3");
        int inputArray3[] = {4600, 5200, 5000, 5400, 4800};
        boolean[] outputArray3 = new boolean[5];
        for (int i = 0; i < inputArray3.length; i++) {
            boolean bonus = true;
            if (inputArray3[i] < 5000) {
                bonus = false;
            }
            outputArray3[i] = bonus;
        }
        System.out.print("\n" + Arrays.toString(inputArray3));
        System.out.println("\n" + Arrays.toString(outputArray3));

        System.out.print("\nЗадача 4");
        int inputArray4[] = {460, 520, 500, 0, 480, -50, 100, -100, 60, 200, 300, -70};
        boolean[] outputArray4 = new boolean[12];
        for (int i = 0; i < inputArray4.length; i++) {
            boolean remains = true;
            outputArray4[i] = remains;
            if (inputArray4[i] < 0) {
                outputArray4[i] = false;
                break;
            }
        }
        System.out.print("\n" + Arrays.toString(inputArray4));
        System.out.println("\n" + Arrays.toString(outputArray4));

        System.out.print("\nЗадача 5");
        int inputArray5[] = {460, 520, -50, 0, 480, -50, 100, -100, 60, 200, 300, -70};
        boolean[] outputArray5 = new boolean[12];

      //  boolean profit = true;
        int profit = 0;
        for (int i = 0; i < inputArray5.length; i++) {
            if (inputArray5[i] < 0) {
                outputArray5[i] = false;
            }else{
                outputArray5[i] = true;
                profit+=1;
            }
        }
        System.out.print("\n" + Arrays.toString(inputArray5));
        System.out.print("\n" + Arrays.toString(outputArray5));
        System.out.println("\nРентабельных мемяцев (прибыль >0): " + profit);

    }
}
