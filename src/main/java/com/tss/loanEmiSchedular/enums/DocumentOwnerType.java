package com.tss.loanEmiSchedular.enums;

/**
 * Identifies which kind of entity a Document row belongs to, so that the
 * single Document table can serve profile pictures (owned by a User),
 * KYC documents (owned by a Loan application) and loan agreements
 * (also owned by a Loan) without needing three separate tables.
 */
public enum DocumentOwnerType {
    USER,
    LOAN
}
