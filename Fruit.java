import java.util.Scanner;

class FruitJuice{
    int product_code;
    String flavour;
    String pack_type;
    int pack_size;
    int product_price;

    FruitJuice(){
        product_code=0;
        flavour="";
        pack_type="";
        pack_size=0;
        product_price=0;
    }
    
    void input(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Product code: ");
        product_code=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Flavour: ");
        flavour=sc.nextLine();
        System.out.println("Enter Pack type: ");
        pack_type=sc.nextLine();
        System.out.println("Enter Pack size: ");
        pack_size=sc.nextInt();
        System.out.println("Enter Product price: ");
        product_price=sc.nextInt();
        sc.close();  
    }

    void discount(){
        product_price-=(product_price*10/100);
    }
    
    void display(){
         System.out.println("Enter Product code: "+product_code);
         System.out.println("Enter Flavour:   "+flavour);
         System.out.println("Enter Pack type: "+pack_type+"ml");
         System.out.println("Enter Pack size: "+pack_size);
         System.out.println("Enter Product price: "+product_price);
    }
}

public class Fruit{
    public static void main(String[] args) {
        FruitJuice fj=new FruitJuice();
        fj.input();
        fj.discount();
        fj.display();
    }
}


