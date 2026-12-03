package com.sportsnews.constants;

import java.time.format.DateTimeFormatter;

public enum DateFormatEnum {

	DATE_MM_DD_YYYY("MM-dd-yyyy"),
	DATE_TIME_SEC_MILI_SEC("MM-dd-yyyy HH-mm-ss.SSS"),
	DATE_MMM("MMM"),
	DATE_YYYY("YYYY");

	private final String pattern;
	private final DateTimeFormatter formatter;

	DateFormatEnum(String pattern) {
		this.pattern = pattern;
		this.formatter = DateTimeFormatter.ofPattern(pattern);
	}

	public String getPattern() {
		return pattern;
	}

	public DateTimeFormatter getFormatter() {
		return formatter;
	}

	/**
	 * Kept for backward compatibility with existing callers that do
	 * DateFormatEnum.X.toString()
	 */
	@Override
	public String toString() {
		return pattern;
	}
}