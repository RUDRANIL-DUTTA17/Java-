import java.util.Scanner;

public class DigitalCamera {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Printed Price of the Camera: ");
        double price = sc.nextDouble();

        double discountPrice = price - (price * 0.10); // 10% discount
        double finalAmount = discountPrice + (discountPrice * 0.06); // 6% GST

        System.out.println("Price after 10% discount: Rs. " + discountPrice);
        System.out.println("Final Amount after 6% GST: Rs. " + finalAmount);
        sc.close();
    }
}
