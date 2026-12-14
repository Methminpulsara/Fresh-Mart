package com.esoft.util;

import com.esoft.service.InputValidator;

import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;


    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readText(String prompt){
        System.out.print(prompt);
        if(!scanner.hasNextLine()){
            return "0";
        }
        return scanner.nextLine().trim();
    }
    public int readInteger(String prompt, int minimum, int maximum) {
        while (true) {
            String value = readText(prompt);
            if (InputValidator.isNonNegativeInteger(value)) {
                int number = InputValidator.toInteger(value);
                if (number >= minimum && number <= maximum) return number;
            }
            System.out.println("Enter a whole number from " + minimum + " to " + maximum + ".");
        }
    }

    public double readPositiveAmount(String prompt) {
        while (true) {
            String value = readText(prompt);
            if (InputValidator.isPositiveAmount(value)) return InputValidator.toAmount(value);
            System.out.println("Enter an amount greater than zero, with up to 2 decimal places.");
        }
    }


}
