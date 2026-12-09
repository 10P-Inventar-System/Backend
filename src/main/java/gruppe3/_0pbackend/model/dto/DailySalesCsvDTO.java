package gruppe3._0pbackend.model.dto;

import com.opencsv.bean.CsvBindByName;

public class DailySalesCsvDTO {

    @CsvBindByName(column = "Dato")
    private String date; // dato er String, da CSV-filen indeholder dato som tekst. Vi konverterer den senere til LocalDate med DateTimeFormatter i DailySalesImportService, så Java kan læse dato.

    @CsvBindByName(column = "Status")
    private String status;

    @CsvBindByName(column = "C/L - Mælk") //Fortæller OpenCSV - Find kolonnen med overskrift: C/L - Mælk - læs værdien i kolonnen - gem værdien i Java-feltet clMilk.
    private Integer clMilk; // Vi bruger Integer frem for int, da vi både arbejder med 0 og null værdier. Der skal adskilles mellem 0 solgte og ingen data (null).

    @CsvBindByName(column = "C/L - Havre")
    private Integer clOat;

    @CsvBindByName(column = "Flat White - Mælk")
    private Integer flatWhiteMilk;

    @CsvBindByName(column = "Flat White - Havre")
    private Integer flatWhiteOat;

    @CsvBindByName(column = "Cortado - Mælk")
    private Integer cortadoMilk;

    @CsvBindByName(column = "Cortado - Havre")
    private Integer cortadoOat;

    @CsvBindByName(column = "Americano")
    private Integer americano;

    @CsvBindByName(column = "Iced Americano")
    private Integer icedAmericano;

    @CsvBindByName(column = "Iced Latte")
    private Integer icedLatte;

    @CsvBindByName(column = "Filter")
    private Integer filter;

    @CsvBindByName(column = "Espresso")
    private Integer espresso;

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public Integer getClMilk() {
        return clMilk;
    }

    public Integer getClOat() {
        return clOat;
    }

    public Integer getFlatWhiteMilk() {
        return flatWhiteMilk;
    }

    public Integer getFlatWhiteOat() {
        return flatWhiteOat;
    }

    public Integer getCortadoMilk() {
        return cortadoMilk;
    }

    public Integer getCortadoOat() {
        return cortadoOat;
    }

    public Integer getAmericano() {
        return americano;
    }

    public Integer getIcedAmericano() {
        return icedAmericano;
    }

    public Integer getIcedLatte() {
        return icedLatte;
    }

    public Integer getFilter() {
        return filter;
    }

    public Integer getEspresso() {
        return espresso;
    }
}
