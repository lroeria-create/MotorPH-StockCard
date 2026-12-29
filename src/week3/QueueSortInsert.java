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
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class QueueSortInsert {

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
        Queue<StockRecord> mainQueue = new LinkedList<>();
        List<String> headers = new ArrayList<>();
        boolean dataStarted = false;

        // READ CSV: Keep top headers and enqueue records into mainQueue (FIFO)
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
                    mainQueue.offer(new StockRecord(p[0], p[1], p[2], p[3], p[4]));
                }
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
            return;
        }

        // SORT: Repeatedly find the earliest record in mainQueue and move it to sortedQueue
        Queue<StockRecord> sortedQueue = new LinkedList<>();
        while (!mainQueue.isEmpty()) {
            int size = mainQueue.size();
            StockRecord smallest = mainQueue.poll();

            // Cycle through remaining items in mainQueue to find the smallest one
            for (int i = 1; i < size; i++) {
                StockRecord current = mainQueue.poll();
                if (current.compareTo(smallest) < 0) {
                    mainQueue.offer(smallest);
                    smallest = current;
                } else {
                    mainQueue.offer(current);
                }
            }
            sortedQueue.offer(smallest);
        }

        // INSERT: Add one new record in sorted order by cycling through sortedQueue
        StockRecord newUnit = new StockRecord("3/5/2023", "New", "Yamaha", "250XYZ6666", "On-hand");
        boolean exists = false;

        for (StockRecord item : sortedQueue) {
            if (item.engineNo.equalsIgnoreCase(newUnit.engineNo)) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            int size = sortedQueue.size();
            boolean inserted = false;

            for (int i = 0; i < size; i++) {
                StockRecord front = sortedQueue.poll();
                if (!inserted && newUnit.compareTo(front) <= 0) {
                    sortedQueue.offer(newUnit);
                    inserted = true;
                }
                sortedQueue.offer(front);
            }
            if (!inserted) {
                sortedQueue.offer(newUnit);
            }
            System.out.println("Inserted: " + newUnit.toCsv());
        }

        // WRITE CSV: Return original headers and dequeue sorted records to file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CSV_FILE))) {
            for (String h : headers) {
                bw.write(h);
                bw.newLine();
            }
            int savedCount = sortedQueue.size();
            while (!sortedQueue.isEmpty()) {
                bw.write(sortedQueue.poll().toCsv());
                bw.newLine();
            }
            System.out.println("Saved " + savedCount + " sorted records.");
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }
    }
}

