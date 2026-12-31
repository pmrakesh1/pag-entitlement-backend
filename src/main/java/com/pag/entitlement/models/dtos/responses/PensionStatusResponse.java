package com.pag.entitlement.models.dtos.responses;

public class PensionStatusResponse {
    private String ppoNumber;
    private String status;
    private String lastUpdated;

    public String getPpoNumber() { return ppoNumber; }
    public void setPpoNumber(String ppoNumber) { this.ppoNumber = ppoNumber; }
    public String getStatus() { return status;
    }
    public void setStatus(String status) { this.status = status; }
    public String getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(String lastUpdated) { this.lastUpdated = lastUpdated; }
}
