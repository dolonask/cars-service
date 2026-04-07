package kg.megalab.cars_service.service;

import kg.megalab.cars_service.model.dto.EmployeeCreateDto;
import kg.megalab.cars_service.model.dto.EmployeeDto;

public interface EmployeeService {

    EmployeeDto create(EmployeeCreateDto employeeCreateDto);


}
