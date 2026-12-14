package gruppe3._0pbackend.mapper;

public interface MapperTo<Source, Target> {

    Target mapTo(Source source);

    // Product --> ProductDTO
}