package https.github.com.aleksizo.medical.git.medicalclinic;

import lombok.Getter;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository

public class PatientRepository {
    // Lombok -> Boilerplate ( szablonowy kod )
    // Adnotacja getter z lomboka która zapewnia nam domyslny getter z przez który możemy wziąc pacjentów (akcesor)
    @Getter
    // TODO : osobna metoda do wyswietlenia pacjentow
    private final List<Patient> patients = new ArrayList<>();

    public PatientRepository() {
        patients.add(new Patient("jan.kowalski@mail.com", "haslo123", "ABC123456", "Jan", "Kowalski", "500100200", LocalDate.of(1985, 3, 14)));
        patients.add(new Patient("anna.nowak@mail.com", "haslo456", "DEF234567", "Anna", "Nowak", "501200300", LocalDate.of(1992, 7, 22)));
        patients.add(new Patient("piotr.wisniewski@mail.com", "haslo789", "GHI345678", "Piotr", "Wiśniewski", "502300400", LocalDate.of(1978, 11, 5)));
        patients.add(new Patient("katarzyna.wojcik@mail.com", "haslo000", "JKL456789", "Katarzyna", "Wójcik", "503400500", LocalDate.of(2000, 1, 30)));
        patients.add(new Patient("tomasz.kaminski@mail.com", "haslo111", "MNO567890", "Tomasz", "Kamiński", "504500600", LocalDate.of(1995, 9, 18)));
    }

    public List<Patient> findAll() {
        return Collections.unmodifiableList(patients);
    }

    //Metoda zwracajaca pacjenta jako optional poniewaz , nie zawsze mozemy byc pewni ze zostanie on znaleziony
    // TODO : walidacja null dla pacjetna sprawdzanie czy nie jest nullem
    public Optional<Patient> findByEmail(String email) {
        return patients.stream()
                .filter(patient -> patient.getEmail().equals(email))
                .findFirst();
    }

    // zapisanie nowego pacjenta - dodajemy go na koniec listy i zwracamy.
    // Zwracamy zapisanego pacjenta,
    public Patient save(Patient patient) {
        patients.add(patient);
        return patient;
    }

    // Usuwa przekazanego pacjenta z listy.
    // TODO dodać wyjatek jak nie istnieje pacjent
    public void delete(Patient patient) {
        patients.remove(patient);
    }
}
