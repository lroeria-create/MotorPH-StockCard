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

public class ArraySortInsert {

    static final String CSV_FILE = "MotorPH_StockCard.csv";
    static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("M/d/yyyy");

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
        StockRecord[] stock = new StockRecord[100];
        List<String> headers = new ArrayList<>();
        int count = 0;
        boolean dataStarted = false;

        // READ CSV (keeps original headers and loads records)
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
                if (!clean.isEmpty() && count < stock.length) {
                    String[] p = line.split(",");
                    stock[count++] = new StockRecord(p[0], p[1], p[2], p[3], p[4]);
                }
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
            return;
        }

        // SORT (Insertion Sort: Date -> Stock Label -> Status)
        for (int i = 1; i < count; i++) {
            StockRecord key = stock[i];
            int j = i - 1;
            while (j >= 0 && stock[j].compareTo(key) > 0) {
                stock[j + 1] = stock[j];
                j--;
            }
            stock[j + 1] = key;
        }

        // INSERT ONE RECORD IN SORTED ORDER (skip if Engine Number already exists)
        StockRecord newUnit = new StockRecord("3/5/2023", "New", "Yamaha", "250XYZ9999", "On-hand");
        boolean exists = false;
        for (int i = 0; i < count; i++) {
            if (stock[i].engineNo.equalsIgnoreCase(newUnit.engineNo)) {
                exists = true;
                break;
            }
        }

        if (!exists && count < stock.length) {
            int pos = count;
            while (pos > 0 && stock[pos - 1].compareTo(newUnit) > 0) {
                stock[pos] = stock[pos - 1];
                pos--;
            }
            stock[pos] = newUnit;
            count++;
            System.out.println("Inserted: " + newUnit.toCsv());
        }

        // WRITE CSV (returns headers and writes sorted records)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CSV_FILE))) {
            for (String h : headers) {
                bw.write(h);
                bw.newLine();
            }
            for (int i = 0; i < count; i++) {
                bw.write(stock[i].toCsv());
                bw.newLine();
            }
            System.out.println("Saved " + count + " sorted records.");
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }
    }
}
