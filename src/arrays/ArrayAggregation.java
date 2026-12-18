package arrays;

public class ArrayAggregation {

    public static void main(){

        int [] marks = {90, 84, 72, 96, 80};

        int total = 0;

        for (int i = 0; i < marks.length; i++){
            total = total + marks[i];
        }

        System.out.println("Total Marks: " + total);

        double average = (double) total/ marks.length;

        System.out.println("The Average is: " + average);

        int max = marks [0];

        for (int i = 1; i < marks.length; i++){
            if (marks [i] > max){
                max = marks[i];
            }
        }

        System.out.println("The maximum is: " + max);

        int min = marks [0];

        for (int i = 1; i < marks.length; i++){
            if (marks [i] < min){
                min = marks[i];

            }
        }

        System.out.println("The Minimum is: " + min);
    }
}
