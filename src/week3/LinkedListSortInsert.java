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
import java.util.LinkedList;

public class LinkedListSortInsert {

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
        LinkedList<StockRecord> stockList = new LinkedList<>();
        LinkedList<String> headers = new LinkedList<>();
        boolean dataStarted = false;

        // READ CSV: Keep top headers and dynamically add records to LinkedList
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
                    stockList.add(new StockRecord(p[0], p[1], p[2], p[3], p[4]));
                }
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
            return;
        }

        // SORT: Remove each node and insert it into a sorted LinkedList
        LinkedList<StockRecord> sortedList = new LinkedList<>();
        while (!stockList.isEmpty()) {
            StockRecord current = stockList.removeFirst();
            int pos = 0;

            while (pos < sortedList.size() && sortedList.get(pos).compareTo(current) <= 0) {
                pos++;
            }
            sortedList.add(pos, current); // Inserts directly without shifting elements
        }

        // INSERT: Add one new record in sorted order (if Engine Number doesn't exist yet)
        StockRecord newUnit = new StockRecord("3/5/2023", "New", "Yamaha", "250XYZ8888", "On-hand");
        boolean exists = false;

        for (StockRecord item : sortedList) {
            if (item.engineNo.equalsIgnoreCase(newUnit.engineNo)) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            int pos = 0;
            while (pos < sortedList.size() && sortedList.get(pos).compareTo(newUnit) <= 0) {
                pos++;
            }
            sortedList.add(pos, newUnit);
            System.out.println("Inserted: " + newUnit.toCsv());
        }

        // WRITE CSV: Return original headers and save sorted records back to file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CSV_FILE))) {
            for (String h : headers) {
                bw.write(h);
                bw.newLine();
            }
            for (StockRecord item : sortedList) {
                bw.write(item.toCsv());
                bw.newLine();
            }
            System.out.println("Saved " + sortedList.size() + " sorted records.");
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }
    }
}

