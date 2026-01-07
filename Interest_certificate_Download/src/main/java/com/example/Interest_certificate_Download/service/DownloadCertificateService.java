package com.example.Interest_certificate_Download.service;

import com.example.Interest_certificate_Download.model.DownloadCertificate;
import com.example.Interest_certificate_Download.repository.DownloadCertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DownloadCertificateService {

    @Autowired
    private DownloadCertificateRepository downloadRecordRepository;

    public DownloadCertificate handleDownload(String userId, String type) {
        Optional<DownloadCertificate> existingRecord = downloadRecordRepository.findByUserIdAndType(userId, type);

        if (existingRecord.isPresent()) {
            // If the record exists, increment noOfTimesDownloaded
            DownloadCertificate record = existingRecord.get();
            record.setNoOfTimesDownloaded(record.getNoOfTimesDownloaded() + 1);
            return downloadRecordRepository.save(record);
        } else {
            // If not, create a new record
            DownloadCertificate newRecord = new DownloadCertificate();
            newRecord.setUserId(userId);
            newRecord.setType(type);
            newRecord.setNoOfTimesDownloaded(1);
            return downloadRecordRepository.save(newRecord);
        }
    }
}
