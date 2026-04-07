package kg.megalab.cars_service.model.dto;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class EmployeeCreateDto {
    String firstName;
    String lastName;
    AccountCreateDto account;
    List<Long> carIds;
}
