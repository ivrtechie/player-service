package com.sportsnews.constants;

public enum AppConstants {

	RESOURCE_NOT_FOUND("Not Found"),
	NO_CONTENT("No Content"),
	INVALID_INPUT("Invalid Data"),
	SUCCESS("SUCCESS");

	private final String appConstant;
	
	private AppConstants(String appConstant) {
		this.appConstant = appConstant;
	}

	public String getAppConstant() {
		return this.appConstant;
	}
}
