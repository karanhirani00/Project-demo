package com.tss.loanEmiSchedular.entity;

import com.tss.loanEmiSchedular.enums.DocumentOwnerType;
import com.tss.loanEmiSchedular.enums.DocumentType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Reference to a file stored in third-party cloud storage (Section 3.9).
 * The actual binary file NEVER lives in this database — only the cloud
 * storage URL and metadata do. This one table covers all three file
 * categories the requirements call for:
 *   - PROFILE_PICTURE   (ownerType = USER, ownerId = User.id)
 *   - KYC_ID_PROOF / KYC_INCOME_PROOF (ownerType = LOAN, ownerId = Loan.id)
 *   - LOAN_AGREEMENT    (ownerType = LOAN, ownerId = Loan.id, system-generated)
 *
 * A generic (ownerType, ownerId) pair is used instead of two separate
 * foreign keys so the same table can serve both owners without either
 * column being permanently null.
 */
@Entity
@Table(name = "documents")
@Getter
@Setter
public class Document extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentOwnerType ownerType;

    // Id of the User (for PROFILE_PICTURE) or Loan (for KYC_* / LOAN_AGREEMENT)
    // this document belongs to.
    @Column(nullable = false)
    private Long ownerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentType documentType;

    // URL returned by the cloud storage provider. This is the only place
    // the file "lives" as far as the database is concerned.
    @Column(nullable = false)
    private String fileUrl;

    private String fileType;

    private Long fileSizeBytes;

    private LocalDateTime uploadedAt;

    // Soft-delete flag: when a borrower account (or the owning loan) is
    // soft-deleted, associated documents are marked for cloud-storage
    // cleanup instead of being deleted immediately (Section 3.9 / 4.6).
    private boolean isDeleted = false;
}
