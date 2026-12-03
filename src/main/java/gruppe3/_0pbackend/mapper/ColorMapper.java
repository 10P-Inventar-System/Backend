//package gruppe3._0pbackend.mapper;
//
//import gruppe3._0pbackend.model.Color;
//import gruppe3._0pbackend.model.dto.ColorDTO;
//import org.springframework.stereotype.Component;
//
//@Component
//public class ColorMapper implements Mapper<Color, ColorDTO> {
//
//    @Override
//    public ColorDTO mapTo(Color color) {
//    return new ColorDTO (
//            color.getGreen(),
//            color.getYellow(),
//            color.getRed()
//        );
//    }
//        @Override
//        public Color mapFrom(ColorDTO colorDTO) {
//            return new Color (
//                    colorDTO.green(),
//                    colorDTO.yellow(),
//                    colorDTO.red()
//            );
//    }
//
//}
