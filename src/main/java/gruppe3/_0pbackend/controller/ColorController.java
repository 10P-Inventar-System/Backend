//package gruppe3._0pbackend.controller;
//
//import gruppe3._0pbackend.model.dto.ColorDTO;
//import gruppe3._0pbackend.service.ColorService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/color")
//public class ColorController {
//
//    private final ColorService colorService;
//
//    public ColorController(ColorService colorService) {
//        this.colorService = colorService;
//    }
//
//    @GetMapping("/all")
//    public ResponseEntity<List<ColorDTO>> getAll() {
//        return ResponseEntity.ok(colorService.getAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<ColorDTO> getById(@PathVariable("id") Long id) {
//        return ResponseEntity.ok(colorService.getById(id));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<ColorDTO> update(@PathVariable("id") Long id,
//                                           @RequestBody ColorDTO colorDTO) {
//        return ResponseEntity.ok(colorService.update(id, colorDTO));
//    }
//}