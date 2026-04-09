package kg.megalab.cars_service.mapper;

import kg.megalab.cars_service.model.Car;
import kg.megalab.cars_service.model.dto.CarDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class CarMapper {

    public List<CarDto> carsToCarDtos(Set<Car> cars) {
        return cars
                .stream()
                .map(x->{
                    CarDto carDto = new CarDto();
                    carDto.setId(x.getId());
                    carDto.setModel(x.getModel());
                    carDto.setCarNumber(x.getCarNumber());
                    return carDto;
                })
                .toList();
    }


}
