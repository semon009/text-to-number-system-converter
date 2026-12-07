package Number_Converter;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

public class ConversionManager {
    private Vector<NumberSystem> history = new Vector<>();

    public void addAndDisplay(NumberSystem system) {
        history.add(system);
        System.out.println("\nText: " + system.getText() + " | memory size: " + system.getTotalBits() + " bits (" + system.getTotalBytes() + " bytes)");
        System.out.println("-----------------------------------------------------");
        system.displayCompact();
    }

    public void convertAll(String text) {
        NumberSystem[] allSystems = {new BinaryNumber(text), new OctalNumber(text), new DecimalNumber(text), new HexNumber(text)};

        System.out.println("\nText: " + text + " | memory size: " + allSystems[0].getTotalBits() + " bits (" + allSystems[0].getTotalBytes() + " bytes)");
        System.out.println("-----------------------------------------------------");
        for (NumberSystem ns : allSystems) {
            history.add(ns);
            ns.displayCompact();
        }
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("no conversions yet please convert some text");
            return;
        }
        System.out.println("conversion history (" + history.size() + ") :");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i).getFormattedLine());
        }
    }

    public void saveToFile() throws IOException {
        if (history.isEmpty()) {
            System.out.println("nothing to save convert some text first");
            return;
        }

        try (FileWriter writer = new FileWriter("numbers.txt")) {
            for (int i = 0; i < history.size(); i++) {
                writer.write(history.get(i).getFormattedLine() + "\n");
            }
        }
        System.out.println("saved successfully to numbers.txt");
    }
}