package https.github.com.aleksizo.medical.git.medicalclinic;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// Serwisnwarstwa logiki. Kontroler go woła, a on woła repozytorium.
// Tutaj decydujemy co jest błędem brak pacjenta, zajęty email
@Service
@RequiredArgsConstructor // Lombok tworzy konstruktor z polami final
public class PatientService {
    private final PatientRepository patientRepository;

    // wszyscy pacjenci
    public List<PatientDTO> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    private PatientDTO toDto(Patient p) {
        return new PatientDTO(p.getEmail(), p.getFirstName(), p.getLastName());
    }

    // jeden pacjent po emailu, zwrócony jako DTO (bez hasła i innych wrażliwych pól)
    public PatientDTO getPatientByEmail(String email) {
        return toDto(findByEmail(email));
    }

    // jeden pacjent po emailu (pełny obiekt, używany wewnątrz serwisu)
    // Repozytorium zwraca Optional może być puste
    public Patient findByEmail(String email) {
        return patientRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("No patient in base"));
    }

    //  dodanie nowego pacjenta.
    // Email identyfikuje pacjenta (po nim szukamy, usuwamy, edytujemy), więc musi być unikalny.
    // isPresent() zwraca true, jesli jest zwraca wyjatek.
    public PatientDTO addPatient(Patient patient) {
        if (patientRepository.findByEmail(patient.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Patient with this email exists");
        }
        return toDto(patientRepository.save(patient));
    }

    // usuwanie pacjenta po emailu
    // szukamy pacjenta naszą metodą findByEmail jeśli go nie ma rzuci wyjątek.
    public void deleteByEmail(String email) {
        Patient patient = findByEmail(email);
        patientRepository.delete(patient);
    }

    // edycja pacjenta po emailu
    public void update(String email, Patient newData) {

    }

    public void changePassword(String email, String newPassword) {
        Patient patient = findByEmail(email);
        patient.setPassword(newPassword);
        patientRepository.save(patient);
    }
}
