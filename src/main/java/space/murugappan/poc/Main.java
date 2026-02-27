package space.murugappan.poc;

import space.murugappan.poc.service.CsvGenerator;
import space.murugappan.poc.utills.aws.S3Uploader;

public class Main {
    public static void main(String[] args) {

        try {
            String fileName = CsvGenerator.generateCsvFile();
            S3Uploader.uploadFile(fileName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
