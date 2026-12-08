// Name: Sierra Hardy
// Assignment: Module 8 File I/O

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class M8A1 {
    public static void main(String[] args) {
        String inputFile = "pay.csv";
        String outputFile = "output.csv";

        try {
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            // column headings in row 1
            writer.write("EmpID,Rate,Hours,Weekly Pay");
            writer.newLine();

            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split(",");

                // skip blank lines and the heading row if the input file has one
                if (line.length() > 0 && !line.contains("EmpID")) {
                    double rate = Double.parseDouble(parts[1]);
                    double hours = Double.parseDouble(parts[2]);

                    // hours over 40 are paid at 1.5 times the regular rate
                    double weeklyPay;
                    if (hours > 40) {
                        weeklyPay = rate * 40 + rate * 1.5 * (hours - 40);
                    } else {
                        weeklyPay = rate * hours;
                    }

                    String outputLine = parts[0] + "," + parts[1] + "," + parts[2] + "," + String.format("$%.2f", weeklyPay);
                    writer.write(outputLine);
                    writer.newLine();
                }
                line = reader.readLine();
            }

            reader.close();
            writer.close();
            System.out.println("output.csv was written.");
        } catch (IOException e) {
            System.out.println("There was a problem reading or writing the files.");
        }
    }
}