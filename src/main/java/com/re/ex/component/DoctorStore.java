package com.re.ex.component;

import com.re.ex.model.Doctor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class DoctorStore {
    private final List<Doctor> doctors = new ArrayList<>();

    public DoctorStore() {
        doctors.add(new Doctor("BS001", "Nguyen Van A", "0901002003", "Noi tong quat", "doctor-1.jpg"));
        doctors.add(new Doctor("BS002", "Tran Thi B", "0904005006", "Nhi khoa", "doctor-2.jpg"));
    }

    public List<Doctor> findAll() {
        return new ArrayList<>(doctors);
    }

    public Optional<Doctor> findById(String id) {
        return doctors.stream()
                .filter(doctor -> doctor.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public List<Doctor> findByPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            return findAll();
        }
        String normalized = phone.trim();
        List<Doctor> result = new ArrayList<>();
        for (Doctor doctor : doctors) {
            if (doctor.getPhone() != null && doctor.getPhone().contains(normalized)) {
                result.add(doctor);
            }
        }
        return result;
    }

    public boolean add(Doctor doctor) {
        if (doctor == null || doctor.getId() == null || doctor.getId().isBlank()) {
            return false;
        }
        if (findById(doctor.getId()).isPresent()) {
            return false;
        }
        doctors.add(doctor);
        return true;
    }

    public boolean update(Doctor updated) {
        if (updated == null || updated.getId() == null || updated.getId().isBlank()) {
            return false;
        }
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equalsIgnoreCase(updated.getId())) {
                doctors.set(i, updated);
                return true;
            }
        }
        return false;
    }
}

