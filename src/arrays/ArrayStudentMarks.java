package arrays;

public class ArrayStudentMarks {

    public static void main(String[] args){

        int [] marks = {90, 84, 72, 96, 80};

        System.out.println("The third element at index 2: " + marks[2]);

        marks[1] = 95;

        System.out.println("Element length: " + marks.length);

        System.out.println("All array element: ");

        for (int i = 0; i < marks.length; i++){
            System.out.println("index " + i + "=" + marks[i]);
        }

    }
}
