package com.example.Interest_certificate_Download.model;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "downloads") // Replace with your actual table name
public class DownloadCertificate {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long downloadId;
    private String userId;  // Assuming userId is a string, use the appropriate type if not

    private String type; // File type like pdf, jpg, etc.

    private int noOfTimesDownloaded;


}
