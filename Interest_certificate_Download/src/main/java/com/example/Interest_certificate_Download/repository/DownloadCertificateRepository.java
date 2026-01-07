package com.example.Interest_certificate_Download.repository;

import com.example.Interest_certificate_Download.model.DownloadCertificate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DownloadCertificateRepository extends JpaRepository<DownloadCertificate, Long> {

    // Custom query to find record by userId and type
    Optional<DownloadCertificate> findByUserIdAndType(String userId, String type);
}
