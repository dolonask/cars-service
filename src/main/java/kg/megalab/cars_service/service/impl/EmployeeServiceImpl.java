package kg.megalab.cars_service.service.impl;

import kg.megalab.cars_service.mapper.EmployeeMapper;
import kg.megalab.cars_service.model.Account;
import kg.megalab.cars_service.model.Car;
import kg.megalab.cars_service.model.Employee;
import kg.megalab.cars_service.model.dto.AccountDto;
import kg.megalab.cars_service.model.dto.CarDto;
import kg.megalab.cars_service.model.dto.EmployeeCreateDto;
import kg.megalab.cars_service.model.dto.EmployeeDto;
import kg.megalab.cars_service.repo.EmployeeRepo;
import kg.megalab.cars_service.service.AccountService;
import kg.megalab.cars_service.service.CarService;
import kg.megalab.cars_service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final AccountService accountService;
    private final CarService carService;
    private final EmployeeRepo employeeRepo;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(AccountService accountService, CarService carService, EmployeeRepo employeeRepo, EmployeeMapper employeeMapper) {
        this.accountService = accountService;
        this.carService = carService;
        this.employeeRepo = employeeRepo;
        this.employeeMapper = employeeMapper;
    }


    @Override
    public EmployeeDto create(EmployeeCreateDto employeeCreateDto) {
        Account account = accountService.save(employeeCreateDto.getAccount());
        Set<Car> cars = carService.findAllByIds(employeeCreateDto.getCarIds());
        Employee employee = employeeMapper.employeeCreateDtoToEmployee(employeeCreateDto);

        employee.setCars(cars);
        employee.setAccount(account);

        employee = employeeRepo.save(employee);

        return employeeMapper.employeeToEmployeeDto(employee);
    }


}
