package General;


import java.io.*;
import java.util.Properties;

/**
 * Класс для работы с настройками приложения
 * Загружает настройки из файла и предоставляет к ним доступ
 */
public class Settings {
    private Properties properties;  // Хранилище свойств
    private String filename;        // Имя файла с настройками

    /**
     * Конструктор класса Settings
     *
     * @param filename имя файла с настройками
     */
    public Settings(String filename) {
        this.filename = filename;
        this.properties = new Properties();
        loadSettings();  // Загружаем настройки при создании объекта
    }

    /**
     * Загружает настройки из файла
     * Если файл не найден, использует значения по умолчанию
     */
    private void loadSettings() {
        try (InputStream input = new FileInputStream(filename)) {
            // Загружаем свойства из файла
            properties.load(input);
        } catch (IOException e) {
            // Если файл не найден, устанавливаем значения по умолчанию
            properties.setProperty("port", "12345");
            properties.setProperty("server_host", "localhost");
            properties.setProperty("log_file", "file.log");
            System.out.println("Файл настроек не найден, используются значения по умолчанию");
        }
    }

    /**
     * Возвращает порт из настроек
     *
     * @return номер порта
     */
    public int getPort() {
        return Integer.parseInt(properties.getProperty("port", "12345"));
    }

    /**
     * Возвращает хост сервера из настроек
     *
     * @return адрес сервера
     */
    public String getServerHost() {
        return properties.getProperty("server_host", "localhost");
    }

    /**
     * Возвращает имя файла для логирования
     *
     * @return имя лог-файла
     */
    public String getLogFile() {
        return properties.getProperty("log_file", "file.log");
    }
}