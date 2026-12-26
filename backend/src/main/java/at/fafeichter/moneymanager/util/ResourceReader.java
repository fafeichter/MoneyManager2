package at.fafeichter.moneymanager.util;

import org.apache.commons.io.FileUtils;
import org.springframework.util.ResourceUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ResourceReader {

	/**
	 * Liefert eine Datei als {@link String}.
	 *
	 * @param fileLocation Pfad der Datei
	 * @return Datei als String
	 * @throws IOException im Fehlerfall
	 */
	public static String readFileToString(String fileLocation) throws IOException {
		return FileUtils.readFileToString(ResourceUtils.getFile(fileLocation), StandardCharsets.UTF_8);
	}
}