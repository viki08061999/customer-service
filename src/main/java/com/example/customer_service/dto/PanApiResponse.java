package com.example.customer_service.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PanApiResponse {
	
	@JsonProperty("response_Code")
    private String responseCode;

    private List<PanOutput> outputData;

	public String getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}

	public List<PanOutput> getOutputData() {
		return outputData;
	}

	public void setOutputData(List<PanOutput> outputData) {
		this.outputData = outputData;
	}
    
	public static class PanOutput {
		
		private String pan;

        @JsonProperty("pan_status")
        private String panStatus;

        private String name;
        private String fathername;
        private String dob;

        @JsonProperty("seeding_status")
        private String seedingStatus;

		public String getPan() {
			return pan;
		}

		public void setPan(String pan) {
			this.pan = pan;
		}

		public String getPanStatus() {
			return panStatus;
		}

		public void setPanStatus(String panStatus) {
			this.panStatus = panStatus;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getFathername() {
			return fathername;
		}

		public void setFathername(String fathername) {
			this.fathername = fathername;
		}

		public String getDob() {
			return dob;
		}

		public void setDob(String dob) {
			this.dob = dob;
		}

		public String getSeedingStatus() {
			return seedingStatus;
		}

		public void setSeedingStatus(String seedingStatus) {
			this.seedingStatus = seedingStatus;
		}
        
	}
}
