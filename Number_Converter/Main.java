package Number_Converter;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ConversionManager manager = new ConversionManager();
        boolean running = true;

        try {
            while (running) {
                System.out.println("text to number system converter :");
                System.out.println("1 = binary (base 2 | 0-1)");
                System.out.println("2 = octal (base 8 | 0-7)");
                System.out.println("3 = decimal (base 10 | 0-9)");
                System.out.println("4 = hexadecimal (base 16 | 0-9-A-F)");
                System.out.println("5 = show all number systems at once");
                System.out.println("6 = show conversion history");
                System.out.println("7 = save results to numbers.txt");
                System.out.println("8 = exit");
                System.out.print("choose: ");

                try {
                    int choice = Integer.parseInt(sc.nextLine().trim());

                    switch (choice) {
                        case 1 -> {
                            System.out.print("Enter text: ");
                            String text = sc.nextLine();
                            NumberSystem ns = new BinaryNumber(text);
                            manager.addAndDisplay(ns);
                        }
                        case 2 -> {
                            System.out.print("Enter text: ");
                            String text = sc.nextLine();
                            NumberSystem ns = new OctalNumber(text);
                            manager.addAndDisplay(ns);
                        }
                        case 3 -> {
                            System.out.print("Enter text: ");
                            String text = sc.nextLine();
                            NumberSystem ns = new DecimalNumber(text);
                            manager.addAndDisplay(ns);
                        }
                        case 4 -> {
                            System.out.print("Enter text: ");
                            String text = sc.nextLine();
                            NumberSystem ns = new HexNumber(text);
                            manager.addAndDisplay(ns);
                        }
                        case 5 -> {
                            System.out.print("Enter text: ");
                            String text = sc.nextLine();
                            manager.convertAll(text);
                        }
                        case 6 -> manager.showHistory();
                        case 7 -> manager.saveToFile();
                        case 8 -> {
                            running = false;
                        }
                        default -> System.out.println("please choose a number between 1 and 8");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("input error please enter a valid menu number");
                } catch (IllegalArgumentException e) {
                    System.out.println("validation error " + e.getMessage());
                } catch (IOException e) {
                    System.out.println("file error " + e.getMessage());
                }
            }
        } finally {
            System.out.println("program closed");
        }
    }
}