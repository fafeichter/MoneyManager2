package at.fafeichter.moneymanager.util;

import org.springframework.http.MediaType;

public class CustomMediaType {

	public static final MediaType APPLICATION_CSV;
	public static final String APPLICATION_CSV_VALUE = "text/csv";

	static {
		APPLICATION_CSV = new MediaType("text", "csv");
	}
}