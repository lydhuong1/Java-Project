package project;

public class Basic2 {

    public static void main(String[] args) {

        int [] values = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i=0; i<values.length; i++) {
            sum = values[i] + sum;
        }
        System.out.println(sum/values.length);
    }
}
