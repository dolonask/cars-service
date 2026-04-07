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
@Table(name = "employees")
public class Employee {

    @Id
            @GeneratedValue
    Long id;
    String firstName;
    String lastName;

    @OneToOne
    Account account;

    @ManyToMany
            @JoinTable(name = "employee_cars",
            joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn(name = "car_id"))
    Set<Car> cars;

}
