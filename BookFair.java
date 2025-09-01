import java.util.Scanner;

class BookFair1 {
    String Bname;
    double price;

    // (i) Default constructor
    BookFair1() {
        Bname = "";
        price = 0.0;
    }

    // (ii) Input method
    void Input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book Name: ");
        Bname = sc.nextLine();
        System.out.print("Enter Book Price: ");
        price = sc.nextDouble();
        sc.close();
    }

    // (iii) Calculate discount
    void calculate() {
        if (price <= 1000) {
            price = price - (price * 2 / 100.0);
        } else if (price <= 3000) {
            price = price - (price * 10 / 100.0);
        } else {
            price = price - (price * 15 / 100.0);
        }
    }

    // (iv) Display
    void display() {
        System.out.println("Book Name: " + Bname);
        System.out.println("Final Price after Discount: Rs. " + price);
    }

    // Main method

}

public class BookFair {
        public static void main(String[] args) {
        BookFair1 obj = new BookFair1();
        obj.Input();
        obj.calculate();
        obj.display();
    }
}
