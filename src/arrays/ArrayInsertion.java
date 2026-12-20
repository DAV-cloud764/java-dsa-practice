package arrays;

public class ArrayInsertion {

    public static void main(String[] args){
        int [] numbers = new int [6];

        numbers [0] = 10;
        numbers [1] = 20;
        numbers [2] = 30;
        numbers [3] = 40;
        numbers [4] = 50;

        int size = 5;

        int value = 25;
        int insertAt = 2;

        for (int i = size - 1; i >= insertAt; i--){
            numbers [i + 1] = numbers [i];
        }

        numbers[insertAt] = value;

        size++;

        System.out.println("Array after insertion:");

        for (int i = 0; i < size; i++) {

            System.out.println("Index " + i + " = " + numbers[i]);

        }
    }
}
