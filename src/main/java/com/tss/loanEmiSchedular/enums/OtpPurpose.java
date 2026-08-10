package com.tss.loanEmiSchedular.enums;

/**
 * Represents the reason an OTP was generated.
 * Every Otp row must be tied to exactly one purpose so that an OTP
 * issued for one flow (e.g. registration) cannot be reused for another
 * (e.g. password reset).
 */
public enum OtpPurpose {
    EMAIL_VERIFICATION,
    PASSWORD_RESET,
    MOBILE_NUMBER_CHANGE
}
