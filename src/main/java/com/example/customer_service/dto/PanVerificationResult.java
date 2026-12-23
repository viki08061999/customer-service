package com.example.customer_service.dto;

public class PanVerificationResult {
	
	private boolean verified;
    private String panStatus;
    private String nameMatch;
    private String dobMatch;
    private String seedingStatus;
    private String message;
	public boolean isVerified() {
		return verified;
	}
	public void setVerified(boolean verified) {
		this.verified = verified;
	}
	public String getPanStatus() {
		return panStatus;
	}
	public void setPanStatus(String panStatus) {
		this.panStatus = panStatus;
	}
	public String getNameMatch() {
		return nameMatch;
	}
	public void setNameMatch(String nameMatch) {
		this.nameMatch = nameMatch;
	}
	public String getDobMatch() {
		return dobMatch;
	}
	public void setDobMatch(String dobMatch) {
		this.dobMatch = dobMatch;
	}
	public String getSeedingStatus() {
		return seedingStatus;
	}
	public void setSeedingStatus(String seedingStatus) {
		this.seedingStatus = seedingStatus;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
    
    	
}
