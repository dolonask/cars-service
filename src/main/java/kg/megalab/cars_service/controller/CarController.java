package kg.megalab.cars_service.controller;

import kg.megalab.cars_service.model.dto.CarCreateDto;
import kg.megalab.cars_service.model.dto.CarDto;
import kg.megalab.cars_service.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    @Autowired
    private CarService carService;

    @PostMapping()
    public ResponseEntity<?> save(@RequestBody CarCreateDto carCreateDto){
        CarDto carDto = carService.create(carCreateDto);
        return ResponseEntity.ok(carDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id){
        CarDto carDto = carService.findById(id);
        return ResponseEntity.ok(carDto);
    }

    @GetMapping()
    public ResponseEntity<?> findAll(){
        List<CarDto> carDtos = carService.findAll();
        return ResponseEntity.ok(carDtos);
    }
}
