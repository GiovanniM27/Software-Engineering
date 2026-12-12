package client;

import java.util.Scanner;

public class ComputeClient {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        System.out.println(
                "Enter input file:");

        String inputFile =
                scanner.nextLine();

        System.out.println(
                "Enter output file:");

        String outputFile =
                scanner.nextLine();

        System.out.println(
                "Enter delimiter:");

        String delimiter =
                scanner.nextLine();

        System.out.println(
                "Input File: " + inputFile);

        System.out.println(
                "Output File: " + outputFile);

        System.out.println(
                "Delimiter: " + delimiter);

        scanner.close();
    }
}