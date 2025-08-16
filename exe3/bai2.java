package exe3;

import java.util.Scanner;

public class bai2 {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("nhap: ");
        String name = keyboard.nextLine();
        System.out.println("nhap: ");
        int age = keyboard.nextInt();
        System.out.println("Hello" + name + "you are" + age + " years old");

    }
}
