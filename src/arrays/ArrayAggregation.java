package arrays;

public class ArrayAggregation {

    public static void main(String[] args){

        int [] marks = {90, 84, 72, 96, 80};

        int total = marks[0];
        int max = marks[0];
        int min = marks[0];

        for (int i = 1; i < marks.length; i++) {

            // Calculate total
            total = total + marks[i];

            // Find maximum
            if (marks[i] > max) {
                max = marks[i];
            }

            // Find minimum
            if (marks[i] < min) {
                min = marks[i];
            }
        }

        double average = (double) total / marks.length;

        System.out.println("The Total is: " + total);
        System.out.println("The Maximum value is: " + max);
        System.out.println("The Minimum value is: " + min);
        System.out.println("The Average is: " + average);
    }
}
