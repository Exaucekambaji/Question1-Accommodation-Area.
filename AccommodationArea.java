/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.accommodationareaapp;

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class AccommodationArea {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccommodationAreaApp gym = new GymArea();
        AccommodationAreaApp swimming = new SwimmingArea();
        AccommodationAreaApp activeArea = gym;

        boolean running = true;

        while (running) {
            System.out.println("===== Accommodation Control Menu =====");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON light (1–3)");
            System.out.println("Z – Switch OFF light (1–3)");
            System.out.println("R – Report status");
            System.out.println("Q – Quit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim().toUpperCase();

            switch (choice) {
                case "S":
                    System.out.print("Select area (G = Gym, P = Swimming): ");
                    String areaChoice = scanner.nextLine().trim().toUpperCase();
                    if (areaChoice.equals("G")) {
                        activeArea = gym;
                        System.out.println("Gym Area selected.");
                    } else if (areaChoice.equals("P")) {
                        activeArea = swimming;
                        System.out.println("Swimming Area selected.");
                    } else {
                        System.out.println("Invalid area. Please enter G or P.");
                    }
                    break;

                case "W":
                    int add = readPositiveInt(scanner, "How many occupants to add? ");
                    activeArea.addOccupants(add);
                    System.out.println(add + " occupants added.");
                    break;

                case "X":
                    int remove = readPositiveInt(scanner, "How many occupants to remove? ");
                    activeArea.removeOccupants(remove);
                    System.out.println(remove + " occupants removed (if available).");
                    break;

                case "Y":
                    int onLight = readLightNumber(scanner, "Enter light number to switch ON (1–3): ");
                    if (activeArea.switchOnLight(onLight)) {
                        System.out.println("Light " + onLight + " switched ON.");
                    }
                    break;

                case "Z":
                    int offLight = readLightNumber(scanner, "Enter light number to switch OFF (1–3): ");
                    if (activeArea.switchOffLight(offLight)) {
                        System.out.println("Light " + offLight + " switched OFF.");
                    }
                    break;

                case "R":
                    activeArea.reportStatus();
                    break;

                case "Q":
                    System.out.println("Exiting application. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    public static int readPositiveInt(Scanner scanner, String prompt) {
        int n;
        while (true) {
            try {
                System.out.print(prompt);
                n = Integer.parseInt(scanner.nextLine().trim());
                if (n < 0) {
                    System.out.println("Please enter a positive number.");
                } else {
                    return n;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public static int readLightNumber(Scanner scanner, String prompt) {
        int n;
        while (true) {
            try {
                System.out.print(prompt);
                n = Integer.parseInt(scanner.nextLine().trim());
                if (n >= 1 && n <= 3) {
                    return n;
                } else {
                    System.out.println("Please enter a number between 1 and 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }
}

