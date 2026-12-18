package arrays;

public class ArrayBasics {

    public static void main (String[] args){
        int [] numbers = {10, 20, 30, 40, 50};

        System.out.println("Element at index 2: " + numbers[2]);

        numbers[2] = 100;

        System.out.println("Element length: " + numbers.length);

        System.out.println("All array elements: ");

        for (int i=0; i < numbers.length; i++){
            System.out.println("index: " + i + "=" + numbers[i]);
        }
    }
}
