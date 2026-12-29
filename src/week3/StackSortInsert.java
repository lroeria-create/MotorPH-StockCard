/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week3;

/**
 *
 * @author HP
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class StackSortInsert {

    static final String CSV_FILE = "MotorPH_StockCard.csv";
    static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("M/d/yyyy");

    // Represents one row from the MotorPH Stock Card CSV
    static class StockRecord {
        LocalDate date;
        String label, brand, engineNo, status;

        StockRecord(String date, String label, String brand, String engineNo, String status) {
            this.date = LocalDate.parse(date.trim(), DATE_FORMAT);
            this.label = label.trim();
            this.brand = brand.trim();
            this.engineNo = engineNo.trim();
            this.status = status.trim();
        }

        // Compare by: 1) Date Entered -> 2) Stock Label -> 3) Status
        int compareTo(StockRecord other) {
            int d = this.date.compareTo(other.date);
            if (d != 0) return d;

            int l = this.label.compareToIgnoreCase(other.label);
            if (l != 0) return l;

            return this.status.compareToIgnoreCase(other.status);
        }

        String toCsv() {
            return date.format(DATE_FORMAT) + "," + label + "," + brand + "," + engineNo + "," + status;
        }
    }

    public static void main(String[] args) {
        Stack<StockRecord> mainStack = new Stack<>();
        List<String> headers = new ArrayList<>();
        boolean dataStarted = false;

        // READ CSV: Keep top headers and push records onto mainStack (LIFO)
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String clean = line.replace("\uFEFF", "").trim();

                if (!dataStarted) {
                    if (!clean.isEmpty() && Character.isDigit(clean.charAt(0))) {
                        dataStarted = true;
                    } else {
                        headers.add(line);
                        continue;
                    }
                }

                if (!clean.isEmpty()) {
                    String[] p = line.split(",");
                    mainStack.push(new StockRecord(p[0], p[1], p[2], p[3], p[4]));
                }
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
            return;
        }

        // SORT: Use a temporary helper stack to sort records (earliest date on top)
        Stack<StockRecord> tempStack = new Stack<>();
        while (!mainStack.isEmpty()) {
            StockRecord current = mainStack.pop();

            // Move smaller items back to mainStack so current lands in its sorted spot
            while (!tempStack.isEmpty() && tempStack.peek().compareTo(current) < 0) {
                mainStack.push(tempStack.pop());
            }
            tempStack.push(current);
        }
        // Now tempStack holds all records sorted with the earliest date at the top

        // INSERT: Add one new record in sorted order (skip if Engine Number exists)
        StockRecord newUnit = new StockRecord("3/5/2023", "New", "Yamaha", "250XYZ7777", "On-hand");
        boolean exists = false;

        for (StockRecord item : tempStack) {
            if (item.engineNo.equalsIgnoreCase(newUnit.engineNo)) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            // Pop earlier records into mainStack until we reach the right insertion spot
            while (!tempStack.isEmpty() && tempStack.peek().compareTo(newUnit) < 0) {
                mainStack.push(tempStack.pop());
            }
            tempStack.push(newUnit);

            // Push the popped records back on top of tempStack
            while (!mainStack.isEmpty()) {
                tempStack.push(mainStack.pop());
            }
            System.out.println("Inserted: " + newUnit.toCsv());
        }

        // WRITE CSV: Pop from top to bottom so CSV saves in sorted ascending order
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CSV_FILE))) {
            for (String h : headers) {
                bw.write(h);
                bw.newLine();
            }
            int savedCount = tempStack.size();
            while (!tempStack.isEmpty()) {
                bw.write(tempStack.pop().toCsv());
                bw.newLine();
            }
            System.out.println("Saved " + savedCount + " sorted records.");
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }
    }
}

