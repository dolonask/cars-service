package kg.megalab.cars_service.service.impl;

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

    @Autowired
    private AccountService accountService;
    @Autowired
    private CarService carService;
    @Autowired
    private EmployeeRepo employeeRepo;
    @Override
    public EmployeeDto create(EmployeeCreateDto employeeCreateDto) {
        Account account = accountService.save(employeeCreateDto.getAccount());
        Set<Car> cars = carService.findAllByIds(employeeCreateDto.getCarIds());
        Employee employee = employeeCreateDtoToEmployee(employeeCreateDto);

        employee.setCars(cars);
        employee.setAccount(account);

        employee = employeeRepo.save(employee);

        return employeeToEmployeeDto(employee);
    }

    private EmployeeDto employeeToEmployeeDto(Employee employee) {
        EmployeeDto employeeDto = new EmployeeDto();
        employeeDto.setId(employee.getId());
        employeeDto.setFirstName(employee.getFirstName());
        employeeDto.setLastName(employee.getLastName());
        employeeDto.setCars(carsToCarDtos(employee.getCars()));
        employeeDto.setAccount(accountToAccountDto(employee.getAccount()));
        return employeeDto;
    }

    private AccountDto accountToAccountDto(Account account) {
        AccountDto accountDto = new AccountDto();
        accountDto.setId(account.getId());
        accountDto.setLogin(account.getLogin());
        accountDto.setPassword(account.getPassword());
        return accountDto;
    }

    private List<CarDto> carsToCarDtos(Set<Car> cars) {
        List<CarDto> carDtos = cars
                .stream()
                .map(x->{
                    CarDto carDto = new CarDto();
                    carDto.setId(x.getId());
                    carDto.setModel(x.getModel());
                    carDto.setCarNumber(x.getCarNumber());
                    return carDto;
                })
                .toList();
        return carDtos;
    }

    private Employee employeeCreateDtoToEmployee(EmployeeCreateDto employeeCreateDto) {
        Employee employee = new Employee();
        employee.setFirstName(employeeCreateDto.getFirstName());
        employee.setLastName(employeeCreateDto.getLastName());
        return employee;
    }
}
