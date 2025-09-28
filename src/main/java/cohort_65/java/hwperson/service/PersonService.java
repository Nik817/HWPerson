package cohort_65.java.hwperson.service;

import cohort_65.java.hwperson.dto.NewPersonDto;
import cohort_65.java.hwperson.dto.PersonDto;
import cohort_65.java.hwperson.dto.UpdatePersonDto;

import java.util.List;

public interface PersonService {

    boolean addPerson(NewPersonDto newPerson);

    PersonDto findPerson(int id);

    boolean removeStudent(int id);

    List<PersonDto> findStudentsByName(String name);

    PersonDto updatePersonByName(UpdatePersonDto updatePerson, int id);

    PersonDto updatePersonByAddress(UpdatePersonDto updatePerson, int id);

    List<PersonDto> findPersonByCity(String city);

}
