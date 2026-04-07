package kg.megalab.cars_service.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Table(name = "cars")
public class Car {
    @Id
            @GeneratedValue
    Long id;
    String model;
    String carNumber;

    @ManyToMany(mappedBy = "cars")
    Set<Employee> employees;
}
