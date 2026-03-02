package org.example;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int number = rand.nextInt(10) + 1; // от 1 до 10

        Scanner sc = new Scanner(System.in);
        System.out.println("Угадай число от 1 до 10!");

        while (true) {
            System.out.print("Твой ответ: ");
            if (sc.hasNextInt()) {
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Круто! Угадал!");
                    break;
                } else if (guess < number) {
                    System.out.println("Мало! Попробуй ещё.");
                } else {
                    System.out.println("Много! Попробуй ещё.");
                }
            } else {
                System.out.println("Пиши только число!");
                sc.next(); // сбрасываем неправильный ввод
            }
        }

        sc.close();
    }
}
