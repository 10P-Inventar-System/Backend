package gruppe3._0pbackend.service;

import com.opencsv.bean.CsvToBeanBuilder;
import gruppe3._0pbackend.mapper.DailySalesMapper;
import gruppe3._0pbackend.model.DailySales;
import gruppe3._0pbackend.model.dto.DailySalesCsvDTO;
import gruppe3._0pbackend.repository.DailySalesRepository;
import jakarta.transaction.Transactional;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

// Henter salgsdata fra CSV-filerne og gemmer dem i databasen.
@Service
public class DailySalesImportService {

    private final DailySalesRepository dailySalesRepository;
    private final DailySalesMapper dailySalesMapper;

    public DailySalesImportService(DailySalesRepository dailySalesRepository, DailySalesMapper dailySalesMapper) {
        this.dailySalesRepository = dailySalesRepository;
        this.dailySalesMapper = dailySalesMapper;
    }

    // Importerer alle CSV-filer i resources/salesData. Dage, der allerede ligger i databasen, springes over.
    // Returnerer antal nye dage.
    @Transactional
    public int importAll() throws IOException {
        int imported = 0;

        Resource[] files = new PathMatchingResourcePatternResolver().getResources("classpath:salesData/*.csv");

        for (Resource file : files) {
            for (DailySalesCsvDTO csvRow : readCsv(file)) {
                DailySales day = dailySalesMapper.mapFrom(csvRow); // CSV-række --> DailySales

                if (dailySalesRepository.findByDate(day.getDate()).isEmpty()) {
                    dailySalesRepository.save(day);
                    imported++;
                }
            }
        }
        return imported;
    }

    // Læser én CSV-fil og returnerer én DTO pr. række.
    private List<DailySalesCsvDTO> readCsv(Resource file) throws IOException {
        try (var reader = new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8)) {
            return new CsvToBeanBuilder<DailySalesCsvDTO>(reader)
                    .withType(DailySalesCsvDTO.class)
                    .withSeparator(',')
                    .build()
                    .parse();
        }
    }
}
