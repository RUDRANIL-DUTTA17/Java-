import java.util.Scanner;

class MovieMagic {
    int year;
    String title;
    float rating;

    // (i) Default constructor
    MovieMagic() {
        year = 0;
        title = "";
        rating = 0.0f;
    }

    // (ii) Accept method
    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Year of Release: ");
        year = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Title of the Movie: ");
        title = sc.nextLine();
        System.out.print("Enter Rating (0.0 to 5.0): ");
        rating = sc.nextFloat();
        sc.close();
    }

    // (iii) Display method
    void display() {
        System.out.println("Movie Title: " + title);
        if (rating >= 0.0 && rating <= 2.0) {
            System.out.println("Rating: Flop");
        } else if (rating <= 3.4) {
            System.out.println("Rating: Semi-hit");
        } else if (rating <= 4.5) {
            System.out.println("Rating: Hit");
        } else if (rating <= 5.0) {
            System.out.println("Rating: Super Hit");
        } else {
            System.out.println("Invalid Rating!");
        }
    }

    // Main method

}
public class movie {
        public static void main(String[] args) {
        MovieMagic obj = new MovieMagic();
        obj.accept();
        obj.display();
    }    
}
