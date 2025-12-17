package com.codemdg.accountclosure.domain.model;

public class ClosureRequest {
    private String accountNumber;
    private String reason;
    private boolean isDataValidated;
    private boolean customerHasConfirmed;
    private String status;

    public ClosureRequest(Builder builder) {
        this.accountNumber = builder.accountNumber;
        this.reason = builder.reason;
        this.isDataValidated = builder.isDataValidated;
        this.customerHasConfirmed = builder.customerHasConfirmed;
        this.status = builder.status;
    }

    public static class Builder {
        private String accountNumber;
        private String reason;
        private boolean isDataValidated;
        private boolean customerHasConfirmed;
        private String status;

        public Builder(String accountNumber) {
            this.accountNumber = accountNumber;
            this.status = "IN PROGRESS";
        }

        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public Builder dataValidated(boolean isDataValidated) {
            this.isDataValidated = isDataValidated;
            return this;
        }

        public Builder customerConfirmed(boolean customerHasConfirmed) {
            this.customerHasConfirmed = customerHasConfirmed;
            return this;
        }

        public ClosureRequest build() {
            return new ClosureRequest(this);
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getReason() {
        return reason;
    }

    public boolean isDataValidated() {
        return isDataValidated;
    }

    public boolean isCustomerHasConfirmed() {
        return customerHasConfirmed;
    }
 

	public void finalizeClosure() {
        if(!this.customerHasConfirmed){
            throw new IllegalStateException("We need the customer's confirmation to close the account");
        }

        this.status = "CLOSED";
	}

	public String getStatus() {
		return status;
	}
}
