package com.example.customer_service.dto;

import java.util.List;

public class PanApiRequest {
	 private List<PanInput> inputData;
	    private String signature;
	    
		public List<PanInput> getInputData() {
			return inputData;
		}
		public void setInputData(List<PanInput> inputData) {
			this.inputData = inputData;
		}
		public String getSignature() {
			return signature;
		}
		public void setSignature(String signature) {
			this.signature = signature;
		}
	    
	    
}
