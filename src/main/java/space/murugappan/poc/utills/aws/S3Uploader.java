package space.murugappan.poc.utills.aws;

import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;

public class S3Uploader {

    private static final String BUCKET_NAME = "mm-poc-fargate-batch-repports-bucket";
    private static final Region REGION = Region.US_EAST_1;

    public static void uploadFile(String filePath) {

        S3Client s3Client = S3Client.builder()
                .region(REGION)
                .credentialsProvider(DefaultCredentialsProvider.create())
                .build();

        File file = new File(filePath);

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(BUCKET_NAME)
                .key("reports/" + file.getName())
                .contentType("text/csv")
                .build();

        s3Client.putObject(putObjectRequest,
                RequestBody.fromFile(file));

        System.out.println("File uploaded successfully to S3!");
    }
}