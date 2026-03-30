import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello SkyPro");
        //Task 1
        System.out.println("Task 1");


        int[] inputArray1 = {20_000, 40_000, 65_000, 110_000, 12_500};
        int sum = 0;
        int sumMax = inputArray1[0];
        int sumMin = inputArray1[0];
        for (int payment : inputArray1) {
            sum += payment;
            if (payment > sumMax) {
                sumMax = payment;
            }
            if (payment < sumMin) {
                sumMin = payment;
            }
        }
        double average = (double) sum / inputArray1.length;
        double[] outputArray1 = {sum, sumMax, sumMin, average};

        System.out.println("inputArray1: " + Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + Arrays.toString(outputArray1));
        //Task 2
        System.out.println("Task2");

        int[] inputArray2 = {22_500, 43_700, 62_300, 78_900, 95_000};
        double[] outputArray2 = new double[inputArray2.length];
        for (int i = 0; i < inputArray2.length; i++) {
            outputArray2[i] = inputArray2[i] * 0.13;

        }
        System.out.println("inputArrays2: " + Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + Arrays.toString(outputArray2));
        //Task 3
        System.out.println("Task3");

        int[] inputArrays3 = {2500, 1050, 950, 6300, 10500};
        boolean[] outputArrays3 = new boolean[inputArrays3.length];
        for (int i = 0; i < inputArrays3.length; i++) {
            if (inputArrays3[i] > 5000) {
                outputArrays3[i] = true;
            } else {
                outputArrays3[i] = false;
            }

        }
        System.out.println("inputArrays3: " + Arrays.toString(inputArrays3));
        System.out.println("outputArrays3: " + Arrays.toString(outputArrays3));
        //Task 4
        System.out.println("Task4");

        int[] inputArrays4 = {2300, 5600, 1700, -3500, 12_500};
        boolean [] outputArrays4 = {true};
        for (int balance : inputArrays4) {
            if (balance < 0) {
                outputArrays4[0] = false;
                break;
            }
        }
        System.out.println("inputArray4: " + Arrays.toString(inputArrays4));
        System.out.println("outputArray4: " + outputArrays4);
        //Task 5
        System.out.println("Task5");

        int[] inputArrays5 = {350_000, 127_000, 225_250, 75_000, 555_000};
        int [] outputArrays5 = {0};
        for (int profit : inputArrays5) {
            if (profit > 0) {
                outputArrays5[0]++;

            }
        }
        System.out.println("inputArrays5: " + Arrays.toString(inputArrays5));
        System.out.println("outputArray5: " + Arrays.toString(outputArrays5));

    }


}



