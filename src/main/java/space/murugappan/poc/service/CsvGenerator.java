package space.murugappan.poc.service;

import com.opencsv.CSVWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class CsvGenerator {
    public static String generateCsvFile() throws IOException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yy_HH-mm-ss");
        String timestamp = LocalDateTime.now().format(formatter);
        String fileName = "employee-report-" + timestamp + ".csv";
        try (CSVWriter writer = new CSVWriter(new FileWriter(fileName))) {
            String[] header = {
                    "Employee ID",
                    "Name",
                    "Department",
                    "Salary",
                    "Date Generated"
            };
            writer.writeNext(header);
            Random random = new Random();
            for (int i = 1; i <= 10; i++) {

                String[] record = {
                        "EMP" + (1000 + i),
                        "Employee_" + i,
                        (i % 2 == 0) ? "Engineering" : "Finance",
                        String.valueOf(40000 + random.nextInt(20000)),
                        LocalDate.now().toString()
                };
                writer.writeNext(record);
            }
        }
        return fileName;
    }
}
