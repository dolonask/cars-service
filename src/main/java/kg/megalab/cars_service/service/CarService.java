package kg.megalab.cars_service.service;

import kg.megalab.cars_service.model.dto.CarCreateDto;
import kg.megalab.cars_service.model.dto.CarDto;

import java.util.List;

public interface CarService {

    CarDto create(CarCreateDto carCreateDto);
    CarDto findById(Long id);
    List<CarDto> findAll();

}
