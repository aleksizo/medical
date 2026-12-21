package https.github.com.aleksizo.medical.git.medicalclinic;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Przyjmuje zapytania HTTP, woła serwis i oddaje wynik.
// @RestController -> to, co zwracają metody, Spring automatycznie zamienia na JSON.
// @RequestMapping("/patients") -> wspólny początek adresu dla wszystkich metod w tej klasie.
@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    // Zwrocenie pelnej listy pacjentow w formacie json
    @GetMapping
    List<PatientDTO> getAll() {
        return patientService.getAllPatients();
    }

    // {email} w adresie to zmienna część. @PathVariable wyciąga ją z adresu i wkłada do parametru "email"
    // (nazwa parametru musi się zgadzać z nazwą w klamrach).
//    @GetMapping("/{email}")
//    PatientDTO getByEmail(@PathVariable String email) {
//        return patientService.getPatientByEmail(email);
//    }

    // Dodanie nowego pacjenta.
    // Dane pacjenta przychodzą jako JSON w treści (body) zapytania.
    // @RequestBody Spring zamienia ten JSON na obiekt Patient (dopasowuje pola po nazwach).
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    PatientDTO addPatient(@RequestBody Patient patient) {
        return patientService.addPatient(patient);
    }

    // Usuwamy pacjenta po emailu.
    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletePatient(@PathVariable String email) {
        patientService.deleteByEmail(email);
    }

    // Edycja pacjenta.
    // @PathVariable -> KTÓREGO pacjenta zmieniamy (email z adresu)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updatePatient(@PathVariable String email, @RequestBody Patient patient) {

    }

    @PatchMapping("/{email}/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void changePassword(@PathVariable String email, @RequestBody ChangePasswordCommand changePasswordCommand) {
        patientService.changePassword(email, changePasswordCommand.password());
    }
}
