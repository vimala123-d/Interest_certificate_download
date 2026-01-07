package com.example.Interest_certificate_Download.controller;
import com.example.Interest_certificate_Download.dto.DownloadCertificateRequest;
import com.example.Interest_certificate_Download.model.DownloadCertificate;
import com.example.Interest_certificate_Download.service.DownloadCertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/downloads")
public class DownloadCertificateController {

    @Autowired
    private DownloadCertificateService downloadRecordService;

    // POST endpoint to handle download logic
    @PostMapping
    public ResponseEntity<DownloadCertificate> handleDownload(@RequestBody DownloadCertificateRequest downloadRequest) {
        DownloadCertificate updatedRecord = downloadRecordService.handleDownload(downloadRequest.userId, downloadRequest.type);
        return ResponseEntity.ok(updatedRecord);
    }
}
