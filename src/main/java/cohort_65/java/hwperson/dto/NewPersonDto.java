package cohort_65.java.hwperson.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class NewPersonDto {
    private Integer id;
    private String firstName;
    private LocalDate birthDate;
    private AddressDto address;
}