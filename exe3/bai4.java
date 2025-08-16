
package exe3;
import java.util.Scanner;
public class bai4 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("nhap: ");
        double num1 = keyboard.nextDouble();
        System.out.println("nhap: ");
        double num2 = keyboard.nextDouble();
        double trungbinh = (num1 + num2) / 2;
        System.out.println("trung binh = " + trungbinh);
    }
}
