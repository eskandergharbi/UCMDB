package com.nettom.ace.ucmdb.domain.dto;

public class ErrorSummaryRow {

    private String neType;
    private long totalAdded;
    private long totalMismatching;
    private long totalErrors;
    private long totalWarnings;

    public ErrorSummaryRow(String neType) {
        this.neType = neType;
    }

    public String getNeType() {
        return neType;
    }

    public long getTotalAdded() {
        return totalAdded;
    }

    public void incrementAdded(long v) {
        this.totalAdded += v;
    }

    public long getTotalMismatching() {
        return totalMismatching;
    }

    public void incrementMismatching(long v) {
        this.totalMismatching += v;
    }

    public long getTotalErrors() {
        return totalErrors;
    }

    public void incrementErrors(long v) {
        this.totalErrors += v;
    }

    public long getTotalWarnings() {
        return totalWarnings;
    }

    public void incrementWarnings(long v) {
        this.totalWarnings += v;
    }
}
