package cohort_65.java.hwperson.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class Person {
    private Integer id;
    private String firstName;
    private LocalDate birthDate;
    private Address address;
}