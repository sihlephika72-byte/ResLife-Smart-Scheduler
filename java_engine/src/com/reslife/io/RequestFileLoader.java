package com.reslife.io;

import com.reslife.ds.CustomLinkedList;
import com.reslife.model.EventBooking;
import com.reslife.model.MaintenanceTicket;
import com.reslife.model.ResidentRequest;
import com.reslife.model.RoomSwapRequest;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class RequestFileLoader {

    public CustomLinkedList<ResidentRequest> loadFromFile(String filePath) {
        CustomLinkedList<ResidentRequest> list = new CustomLinkedList<>();
        File file = new File(filePath);

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length != 8) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }

                String requestId = parts[0];
                String timestamp = parts[1];
                String studentNumber = parts[2];
                String type = parts[3];
                String roomOrVenue = parts[4];
                String detail1 = parts[5];
                String detail2 = parts[6];
                String detail3 = parts[7];

                ResidentRequest request = null;

                switch (type) {
                    case "TICKET":
                        boolean isHazard = Boolean.parseBoolean(detail2);
                        request = new MaintenanceTicket(requestId, studentNumber, roomOrVenue,
                                timestamp, detail1, isHazard, detail3);
                        break;

                    case "SWAP":
                        boolean isMedical = Boolean.parseBoolean(detail2);
                        request = new RoomSwapRequest(requestId, studentNumber, roomOrVenue,
                                timestamp, detail1, isMedical, detail3);
                        break;

                    case "EVENT":
                        int attendance = Integer.parseInt(detail2);
                        String[] equipment = detail3.split(";");
                        request = new EventBooking(requestId, studentNumber, roomOrVenue,
                                timestamp, detail1, attendance, equipment);
                        break;

                    default:
                        System.out.println("Unknown request type: " + type);
                }

                if (request != null) {
                    list.addLast(request);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find '" + filePath + "'. Run Python parser.py first.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format while loading file: " + e.getMessage());
        }

        return list;
    }

    public void exportSchedule(String filePath, CustomLinkedList<ResidentRequest> list) {
        try (PrintWriter writer = new PrintWriter(new File(filePath))) {
            writer.println("=== RESLIFE PRIORITIZED SCHEDULE ===");
            writer.println("Total Active Requests: " + list.size());
            writer.println();

            for (int i = 0; i < list.size(); i++) {
                ResidentRequest req = list.findByIndex(i);
                writer.println((i + 1) + ". " + req.toString());
                writer.println("   Protocol: " + req.getResolutionProtocol());
                writer.println();
            }

            System.out.println("-> Schedule successfully exported to: " + filePath);
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not write to '" + filePath + "'.");
        }
    }
}