package com.sportsnews.constants;

public enum AppConstants {

	RESOURCE_NOT_FOUND("Resource Not Found!"),
	NO_CONTENT("No Content!"),
	INVALID_INPUT("Invalid Data!"),
	INVALID_DATE("Invalid Date!"),
	INVALID_EMAILADDR("Invalid Email Address or Email Address Already Present!"),
	INVALID_FUTURE_DOB("Date of birth cannot be in the future!"),
	SUCCESS("SUCCESS");

	private final String appConstant;
	
	private AppConstants(String appConstant) {
		this.appConstant = appConstant;
	}

	public String getAppConstant() {
		return this.appConstant;
	}
}
