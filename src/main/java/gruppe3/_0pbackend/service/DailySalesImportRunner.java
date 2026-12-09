package gruppe3._0pbackend.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// kører importen af salgsdata eb enkelt gang hver gang programmet starter
@Component
public class DailySalesImportRunner implements CommandLineRunner {

    private final DailySalesImportService importService;

    public DailySalesImportRunner(DailySalesImportService importService) {
        this.importService = importService;
    }

    @Override
    public void run(String... args) throws Exception {
        int imported = importService.importAll();
        System.out.println("Salgsdata: " + imported + " nye dage importeret.");
    }
}
