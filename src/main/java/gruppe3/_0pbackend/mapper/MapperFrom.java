package gruppe3._0pbackend.mapper;

public interface MapperFrom<Source, Target> {

    Target mapFrom(Source source);

    //Salgshistorik - DailySalesCsvDTO --> DailySales

}