package cohort_65.java.hwperson.controller;

import cohort_65.java.hwperson.dto.NewPersonDto;
import cohort_65.java.hwperson.dto.PersonDto;
import cohort_65.java.hwperson.dto.UpdatePersonDto;
import cohort_65.java.hwperson.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonController {

    @Autowired
    private PersonService personService;

    @PostMapping("/person")
    public boolean addPerson(@RequestBody NewPersonDto newPerson) {
        return personService.addPerson(newPerson);
    }

    @GetMapping("/person/{id}")
    public PersonDto findPerson(@PathVariable int id){
        return personService.findPerson(id);
    }

    @DeleteMapping("/person/{id}")
    public boolean deletePerson(@PathVariable int id){
        return personService.removeStudent(id);
    }

    @GetMapping("/person/name/{name}")
    public List<PersonDto> findPersonByName(@PathVariable String name) {
        return personService.findStudentsByName(name);
    }

    @PutMapping("/person/{id}")
    public PersonDto updatePersonByName(@RequestBody UpdatePersonDto updatePerson,
                                    @PathVariable int id) {
        return personService.updatePersonByName(updatePerson, id);
    }

    @PutMapping("/person/{id}")
    public PersonDto updatePersonByAddress(@RequestBody UpdatePersonDto updatePerson,
                                           @PathVariable int id) {
        return personService.updatePersonByAddress(updatePerson, id);
    }

    @GetMapping("/person/name/{city}")
    public List<PersonDto> findPersonByCity(@PathVariable String city) {
        return personService.findPersonByCity(city);
    }

    @GetMapping("/person/name/{city}")
    public List<PersonDto> findPersonByAges(@PathVariable String city) {
        return personService.findPersonByAges(city);
    }
}
