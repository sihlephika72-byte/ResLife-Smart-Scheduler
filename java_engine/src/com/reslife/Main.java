package com.reslife;

import com.reslife.algo.RequestSorter;
import com.reslife.ds.CustomLinkedList;
import com.reslife.io.RequestFileLoader;
import com.reslife.model.MaintenanceTicket;
import com.reslife.model.ResidentRequest;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String inputPath = "../data/validated_requests.txt";
        String outputPath = "../data/final_schedule.txt";

        RequestFileLoader loader = new RequestFileLoader();
        RequestSorter sorter = new RequestSorter();
        CustomLinkedList<ResidentRequest> requests = loader.loadFromFile(inputPath);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== ResLife Smart Scheduler ===");
        System.out.println("Loaded " + requests.size() + " validated requests from Python pipeline.");

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1. View all requests (current order)");
            System.out.println("2. Sort by urgency (Merge Sort - O(n log n))");
            System.out.println("3. Sort by urgency (Insertion Sort - O(n^2))");
            System.out.println("4. View resolution protocols");
            System.out.println("5. Resolve (remove) a request by ID");
            System.out.println("6. Export final schedule to file");
            System.out.println("7. Exit");
            System.out.print("Enter choice (1-7): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n--- Active Requests (" + requests.size() + ") ---");
                    if (requests.isEmpty()) {
                        System.out.println("No active requests.");
                    } else {
                        requests.displayAll();
                    }
                    break;

                case "2":
                    sorter.mergeSort(requests);
                    System.out.println("\n-> Sorted with Merge Sort! Primitive operations: " + sorter.getPrimitiveOps());
                    requests.displayAll();
                    break;

                case "3":
                    sorter.insertionSort(requests);
                    System.out.println("\n-> Sorted with Insertion Sort! Primitive operations: " + sorter.getPrimitiveOps());
                    requests.displayAll();
                    break;

                case "4":
                    System.out.println("\n--- Resolution Protocols ---");
                    for (int i = 0; i < requests.size(); i++) {
                        ResidentRequest req = requests.findByIndex(i);
                        System.out.println(req.getRequestId() + " [" + req.getUrgencyLabel() + "]: " + req.getResolutionProtocol());
                    }
                    break;

                case "5":
                    System.out.print("Enter Request ID to resolve (e.g., REQ-001): ");
                    String id = scanner.nextLine().trim().toUpperCase();
                    boolean removed = requests.remove(new MaintenanceTicket(id, "", "", "", "", false, ""));
                    if (removed) {
                        System.out.println("-> Request " + id + " resolved and removed.");
                    } else {
                        System.out.println("-> Request " + id + " not found.");
                    }
                    break;

                case "6":
                    loader.exportSchedule(outputPath, requests);
                    break;

                case "7":
                    running = false;
                    System.out.println("Exiting ResLife Smart Scheduler. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 7.");
            }
        }

        scanner.close();
    }
}