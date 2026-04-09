package kg.megalab.cars_service.mapper;

import kg.megalab.cars_service.model.Account;
import kg.megalab.cars_service.model.Car;
import kg.megalab.cars_service.model.Employee;
import kg.megalab.cars_service.model.dto.AccountDto;
import kg.megalab.cars_service.model.dto.CarDto;
import kg.megalab.cars_service.model.dto.EmployeeCreateDto;
import kg.megalab.cars_service.model.dto.EmployeeDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

// простой класс -> new, singleton
// @Service, @Repository, @RestController -> bean -> Application Context

// @Component

@Component
public class EmployeeMapper {

    @Autowired
    private AccountMapper accountMapper;
    @Autowired
    private CarMapper carMapper;

    public EmployeeDto employeeToEmployeeDto(Employee employee) {
        EmployeeDto employeeDto = new EmployeeDto();
        employeeDto.setId(employee.getId());
        employeeDto.setFirstName(employee.getFirstName());
        employeeDto.setLastName(employee.getLastName());
        employeeDto.setCars(carMapper.carsToCarDtos(employee.getCars()));
        employeeDto.setAccount(accountMapper.accountToAccountDto(employee.getAccount()));
        return employeeDto;
    }

    public Employee employeeCreateDtoToEmployee(EmployeeCreateDto employeeCreateDto) {
        Employee employee = new Employee();
        employee.setFirstName(employeeCreateDto.getFirstName());
        employee.setLastName(employeeCreateDto.getLastName());
        return employee;
    }
}
