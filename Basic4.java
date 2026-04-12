package project;

import java.util.Scanner;

public class Basic4 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first number:");
        double num1 = input.nextDouble();
        System.out.println("Enter the second number:");
        double num2 = input.nextDouble();
        System.out.println("Their sum is: " + (num1+num2));
        System.out.println("Their difference is: " + (num1-num2));
        System.out.println("Their product is: " + (num1*num2));
        System.out.println("Their division is: " + (num1/num2));
    }
}
