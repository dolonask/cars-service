package kg.megalab.cars_service.service.impl;

import kg.megalab.cars_service.model.Car;
import kg.megalab.cars_service.model.dto.CarCreateDto;
import kg.megalab.cars_service.model.dto.CarDto;
import kg.megalab.cars_service.repo.CarRepo;
import kg.megalab.cars_service.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CarServiceImpl implements CarService {
    @Autowired
    private CarRepo carRepo;

    @Override
    public CarDto create(CarCreateDto carCreateDto) {
        Car car = carCreateDtoToCar(carCreateDto);
        car = carRepo.save(car);
        return carToCarDto(car);
    }

    private CarDto carToCarDto(Car car) {
        CarDto carDto = new CarDto();
        carDto.setId(car.getId());
        carDto.setModel(car.getModel());
        carDto.setCarNumber(car.getCarNumber());
        return carDto;
    }

    private Car carCreateDtoToCar(CarCreateDto carCreateDto) {
        Car car = new Car();
        car.setModel(carCreateDto.getModel());
        car.setCarNumber(carCreateDto.getCarNumber());
        return car;
    }

    @Override
    public CarDto findById(Long id) {
        Car car = carRepo.findById(id).orElseThrow(()-> new RuntimeException("Автомобиль не найден!"));
        return carToCarDto(car);
    }

    @Override
    public List<CarDto> findAll() {
        List<Car> cars = carRepo.findAll();
        return  cars
                .stream()
                .map(this::carToCarDto)
                .toList();
    }

    @Override
    public Set<Car> findAllByIds(List<Long> carIds) {
        List<Car> cars = carRepo.findAllById(carIds);
        return new HashSet<>(cars);
    }
}
