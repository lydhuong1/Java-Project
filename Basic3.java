package project;

public class Basic3 {

    public static void main(String[] args) {

        int [] score = {100, 50, 95, 82, 80, 45};
        for (int printScore:score) {
            if (printScore > 80) {
                System.out.println(printScore);
            }
        }
    }
}
