package cohort_65.java.hwperson.dto;

import cohort_65.java.hwperson.model.Address;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PersonDto {
    Integer id;
    String firstName;
    private LocalDate birthDate;
    private Address address;

}
