export default class FileUtils {
  /**
   * Prüft, ob eine Datei die angegebene Dateiendung hat.
   *
   * @param file Datei
   * @param fileExtension Dateiendung
   */
  static isFileOfType(file: File, fileExtension) {
    return file.name.endsWith(fileExtension);
  }
}
