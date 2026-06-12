package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    private static final StringProcessor stringProcessor = new StringProcessor();

    public static void main(String[] args) {
        logger.info("Start code");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter line: ");
        String input = scanner.nextLine();

        String reversed = stringProcessor.reverse(input);
        String upper = stringProcessor.toUpper(input);

        logger.info("Line reverse: {}", reversed);
        logger.info("Line toUpper: {}", upper);

        scanner.close();
        logger.info("Ending code");
    }
}
