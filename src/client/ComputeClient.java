package client;

import java.util.Scanner;

import networkapi.JobRequest;
import networkapi.JobResponse;
import networkapi.NetworkApiServiceImpl;

public class ComputeClient {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter input file:");

        String inputFile =
                scanner.nextLine();

        System.out.println("Enter output file:");

        String outputFile =
                scanner.nextLine();

        System.out.println("Enter delimiter:");

        String delimiter =
                scanner.nextLine();

        NetworkApiServiceImpl service =
                new NetworkApiServiceImpl();

        JobResponse response =
                service.runJob(
                        new JobRequest(
                                inputFile,
                                outputFile,
                                delimiter));

        System.out.println(
                response.getMessage());

        scanner.close();
    }
}