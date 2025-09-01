import java.util.Scanner;

class Employee {
    double basicPay, DA, HRA, PF, grossPay, netPay;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Basic Pay: ");
        basicPay = sc.nextDouble();
        sc.close();
    }

    void calculate() {
        DA = 0.30 * basicPay;
        HRA = 0.15 * basicPay;
        PF = 0.125 * basicPay;
        grossPay = basicPay + DA + HRA;
        netPay = grossPay - PF;
    }

    void display() {
        System.out.println("Basic Pay: Rs. " + basicPay);
        System.out.println("Dearness Allowance (30%): Rs. " + DA);
        System.out.println("House Rent Allowance (15%): Rs. " + HRA);
        System.out.println("Provident Fund (12.5%): Rs. " + PF);
        System.out.println("Gross Pay: Rs. " + grossPay);
        System.out.println("Net Pay: Rs. " + netPay);
    }

}

public class employee1 {
        public static void main(String[] args) {
        Employee emp = new Employee();
        emp.input();
        emp.calculate();
        emp.display();
    }
}
