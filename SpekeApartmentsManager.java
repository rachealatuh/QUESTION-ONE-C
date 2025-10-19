/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package spekeapartmentsmanager;

/**
 *
 * @author Shakur
 */
public class SpekeApartmentsManager {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO codimport java.util.Scanner;

class GymArea {
    private String areaName = "Gym";
    private int occupants = 0;
    private boolean[] lights = {false, false, false};
    
    public void addOccupants(int n) {
        occupants += n;
    }
    
    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }
    
    public void switchOnLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = true;
        }
    }
    
    public void switchOffLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = false;
        }
    }
    
    public void reportStatus() {
        System.out.println("Area: " + areaName);
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < 3; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
    }
}

class SwimmingArea {
    private String areaName = "Swimming Pool";
    private int occupants = 0;
    private boolean[] lights = {false, false, false};
    
    public void addOccupants(int n) {
        occupants += n;
    }
    
    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }
    
    public void switchOnLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = true;
        }
    }
    
    public void switchOffLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = false;
        }
    }
    
    public void reportStatus() {
        System.out.println("Area: " + areaName);
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < 3; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
    }
}

public class EstateManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        Object activeArea = gym;
        String activeAreaName = "Gym";
        
        boolean running = true;
        
        while (running) {
            System.out.println("\nSpeke Apartments Accommodation Manager");
            System.out.println("S - Select active area (G = Gym, P = Swimming)");
            System.out.println("W - Add occupants");
            System.out.println("X - Remove occupants");
            System.out.println("Y - Switch ON light");
            System.out.println("Z - Switch OFF light");
            System.out.println("R - Report status");
            System.out.println("Q - Quit");
            System.out.print("Enter choice: ");
            
            String choice = scanner.nextLine().toUpperCase();
            
            switch (choice) {
                case "S":
                    System.out.print("Select area (G = Gym, P = Swimming): ");
                    String areaChoice = scanner.nextLine().toUpperCase();
                    if (areaChoice.equals("G")) {
                        activeArea = gym;
                        activeAreaName = "Gym";
                        System.out.println("Gym area selected");
                    } else if (areaChoice.equals("P")) {
                        activeArea = pool;
                        activeAreaName = "Swimming Pool";
                        System.out.println("Swimming Pool area selected");
                    } else {
                        System.out.println("Invalid area choice. Use G or P.");
                    }
                    break;
                    
                case "W":
                    int addNum = getValidInteger(scanner, "Enter number of occupants to add: ");
                    if (activeArea instanceof GymArea) {
                        ((GymArea) activeArea).addOccupants(addNum);
                    } else {
                        ((SwimmingArea) activeArea).addOccupants(addNum);
                    }
                    System.out.println("Added " + addNum + " occupants to " + activeAreaName);
                    break;
                    
                case "X":
                    int removeNum = getValidInteger(scanner, "Enter number of occupants to remove: ");
                    if (activeArea instanceof GymArea) {
                        ((GymArea) activeArea).removeOccupants(removeNum);
                    } else {
                        ((SwimmingArea) activeArea).removeOccupants(removeNum);
                    }
                    System.out.println("Removed " + removeNum + " occupants from " + activeAreaName);
                    break;
                    
                case "Y":
                    int lightOn = getValidLightNumber(scanner, "Enter light number (1-3) to switch ON: ");
                    if (activeArea instanceof GymArea) {
                        ((GymArea) activeArea).switchOnLight(lightOn);
                    } else {
                        ((SwimmingArea) activeArea).switchOnLight(lightOn);
                    }
                    System.out.println("Light " + lightOn + " switched ON in " + activeAreaName);
                    break;
                    
                case "Z":
                    int lightOff = getValidLightNumber(scanner, "Enter light number (1-3) to switch OFF: ");
                    if (activeArea instanceof GymArea) {
                        ((GymArea) activeArea).switchOffLight(lightOff);
                    } else {
                        ((SwimmingArea) activeArea).switchOffLight(lightOff);
                    }
                    System.out.println("Light " + lightOff + " switched OFF in " + activeAreaName);
                    break;
                    
                case "R":
                    System.out.println("\n--- Status Report ---");
                    if (activeArea instanceof GymArea) {
                        ((GymArea) activeArea).reportStatus();
                    } else {
                        ((SwimmingArea) activeArea).reportStatus();
                    }
                    break;
                    
                case "Q":
                    running = false;
                    System.out.println("Thank you for using Speke Apartments Manager. Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }
    
    private static int getValidInteger(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= 0) {
                    return value;
                } else {
                    System.out.println("Please enter a non-negative integer.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
    }
    
    private static int getValidLightNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= 1 && value <= 3) {
                    return value;
                } else {
                    System.out.println("Please enter a number between 1 and 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer between 1 and 3.");
            }
        }
    }
}e application logic here
    }
    
}
