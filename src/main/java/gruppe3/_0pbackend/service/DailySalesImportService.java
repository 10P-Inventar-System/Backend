package gruppe3._0pbackend.service;

import com.opencsv.bean.CsvToBeanBuilder;
import gruppe3._0pbackend.mapper.DailySalesMapper;
import gruppe3._0pbackend.model.DailySales;
import gruppe3._0pbackend.model.dto.DailySalesCsvDTO;
import gruppe3._0pbackend.model.enums.DayStatus;
import gruppe3._0pbackend.repository.DailySalesRepository;
import jakarta.transaction.Transactional;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class DailySalesImportService {

    // Deklarerer en reference til DailySalesRepository
    // som vi kan bruge til at interagere med databasen.
    private final DailySalesRepository dailySalesRepository;
    private final DailySalesMapper dailySalesMapper; // DailySalesImportService skal kunne bede mapperen om at konvertere et CSV DTO-objekt til et DailySales entity-objekt.

    // Konstruktør, hvor Spring injicerer en instans af DailySalesRepository.
    public DailySalesImportService(
            DailySalesRepository dailySalesRepository,
            DailySalesMapper dailySalesMapper) {

        this.dailySalesRepository = dailySalesRepository;
        this.dailySalesMapper = dailySalesMapper;
    }

    //Læser CSV-fil og returnerer en liste med DTO-objekter.
    public List<DailySalesCsvDTO> readCsvFile(String fileName) throws IOException {
        // public: andre klasser kan tilgå metoden
        // List<DailySalesCsvDTO>: metoden returnerer en liste med DTO-objekter
        // String fileName: vi modtager filnavnet som parameter
        // IOException: hvis filen ikke kan læses, sender metoden en læsefejl tilbage til den klasse der kalder metoden.

        var resource = new ClassPathResource("salesData/" + fileName); // Opretter en ClassPathResource, som repræsenterer CSV-filen
        // hvis vi kalder metoden med filnavnet "April SQL.csv", finder Java filen

        try (var reader = new InputStreamReader( // Her åbner vi filen og læser den som tekst med UTF-8 encoding.
                resource.getInputStream(), StandardCharsets.UTF_8)) {

            return new CsvToBeanBuilder<DailySalesCsvDTO>(reader) // Starter opbygningen af CSV-læseren.
                    .withType(DailySalesCsvDTO.class) // fortæller OpenCSV, at hver række skal mappes til et DailySalesCsvDTO-objekt.
                    .withSeparator(',') // fortæller, at kollonerne i CSV-filen er adskilt med komma.
                    .withIgnoreLeadingWhiteSpace(true) // ignorer mellemrum i starten af kolonneværdierne.
                    .build() // færdiggør opsætningen af CSV-læseren.
                    .parse(); // Læser filen og returnerer en liste med DTO-objekter.

        }
    }

    // Importerer vores historiske CSV-data til databasen
    @Transactional
    public int importCsvFile(String fileName) throws IOException {
        // Læser CSV-filen og får en liste med DTO-objekter.
        List<DailySalesCsvDTO> csvRows = readCsvFile(fileName);

        //Liste med salgsdata, der skal gemmes i DB
        List<DailySales> dailySalesToImport = new ArrayList<>();

        //Gennemgår alle rækker fra CSV-filen
        for (DailySalesCsvDTO csvDTO : csvRows) {

            // Konverterer CSV DTO til DailySales entity ved hjælp af mapper klassen.
            DailySales dailySales = dailySalesMapper.mapFrom(csvDTO);

            //Undgår at importerer datoer, der allerede findes i DB
            if (dailySalesRepository.findByDate(dailySales.getDate()).idEmpty()) {
                dailySalesToImport.add(dailySales);
            }
        }

        //Gemmer salgsdata i DB
        dailySalesRepository.saveAll(dailySalesToImport);


    /*/ private DailySales convertToEntity(DailySalesCsvDTO csvDTO) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // fortæller Java hvilken dataformat CSV filerne bruger.

        LocalDate date = LocalDate.parse(csvDTO.getDate(), formatter); // konverterer tekst/String datoerne til en rigtig dato, som Java kan forstå.

        DayStatus dayStatus = DayStatus.valueOf(csvDTO.getStatus().trim()); // status i CSV filerne er teskt/String OPEN/CLOSED --> her konverterer vi det til vores enum DayStatus.
/*/ //Fjernes fordi de nu er i vores DailySalesMapper klasse.


    }
}

