package gruppe3._0pbackend.mapper;

public interface Mapper<Source, Target> {

    Target mapTo(Source s);

    Source mapFrom(Target t);

}
