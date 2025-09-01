//Buzz numbers are those numbers that are divisible by seven or end with seven. For example, 57 is a buzz number because the number ends with seven. Another example is 28 because the number is divisible by seven. Write a program to accept a number and check it is a buzz number or not


import java.util.Scanner;

public class BuzzNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 10 == 7 || num % 7 == 0) {
            System.out.println(num + " is a Buzz Number.");
        } else {
            System.out.println(num + " is NOT a Buzz Number.");
        }
        sc.close();
    }
}
