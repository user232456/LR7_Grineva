package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int number = 7; // загаданное число

        Scanner sc = new Scanner(System.in);

        System.out.println("Угадай число от 1 до 10");

        int guess = sc.nextInt();

        if(guess == number){
            System.out.println("Угадал!");
        }
        else{
            System.out.println("Не угадал");
        }

        sc.close();
    }
}