package org.example.peerless_transaction.service;

import org.example.peerless_transaction.entity.FundTransfer;
import org.example.peerless_transaction.repository.FundTransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class TransferProcessor {

    @Autowired
    private FundTransferRepository transferRepository;

    @Scheduled(fixedRate = 60000) // Runs every minute
    public void processScheduledTransfers() {
        LocalDateTime now = LocalDateTime.now();
        List<FundTransfer> pendingTransfers = transferRepository.findByScheduleDateBeforeAndStatus(now, "PENDING");

        for (FundTransfer transfer : pendingTransfers) {
            try {
                // Simulate transfer execution
                executeTransfer(transfer);

                // Mark transfer as completed
                transfer.setStatus("COMPLETED");
            } catch (Exception e) {
                transfer.setStatus("FAILED");
            }

            transfer.setUpdatedAt(LocalDateTime.now());
            transferRepository.save(transfer);
        }
    }

    private void executeTransfer(FundTransfer transfer) {
        // Add actual transfer logic here (e.g., call to a payment gateway)
        System.out.println("Executing transfer: " + transfer);
    }
}
