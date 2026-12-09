//package gruppe3._0pbackend.service;
//
//import gruppe3._0pbackend.exception.EntityNotFoundException;
//import gruppe3._0pbackend.mapper.ColorMapper;
//import gruppe3._0pbackend.model.Color;
//import gruppe3._0pbackend.model.dto.ColorDTO;
//import gruppe3._0pbackend.repository.ColorRepository;
//import jakarta.transaction.Transactional;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//@Service
//public class ColorService {
//
//
//    private final ColorRepository colorRepository;
//    private final ColorMapper colorMapper;
//
//    public ColorService(ColorRepository colorRepository, ColorMapper colorMapper) {
//        this.colorRepository = colorRepository;
//        this.colorMapper = colorMapper;
//    }
//
//    public List<ColorDTO> getAll() {
//        return colorRepository.findAll()
//                .stream()
//                .map(colorMapper::mapTo)
//                .toList();
//    }
//
//    public ColorDTO getById(Long id) {
//        Color color = findColorById(id);
//        return colorMapper.mapTo(color);
//    }
//
//    @Transactional
//    public ColorDTO update(Long id, ColorDTO colorDTO) {
//        Color color = findColorById(id);
//
//        color.setGreen(colorDTO.green());
//        color.setYellow(colorDTO.yellow());
//        color.setRed(colorDTO.red());
//
//        Color savedColor = colorRepository.save(color);
//        return colorMapper.mapTo(savedColor);
//    }
//
//    private Color findColorById(Long id) {
//        return colorRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Color with that id not found."));
//    }
//
//
//}
