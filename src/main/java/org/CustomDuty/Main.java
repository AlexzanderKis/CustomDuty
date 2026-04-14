package org.CustomDuty;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Price in rub: ");
        inputCheck(input);
        int price = input.nextInt();

        System.out.print("Weight in kg: ");
        inputCheck(input);
        int weightKg = input.nextInt();

        System.out.print("Your fee is: " + CustomsService.feeCalc(weightKg, price));
    }

    public static void inputCheck(Scanner input) {
        while (!input.hasNextInt()) {
            System.out.println("WE need numbers");
            input.next();
        }
    }
}