package com.example.doctorserver;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    private final DoctorRepository repository;

    public DoctorController(DoctorRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<DoctorResponse> getAll() {
        return repository.findAll().stream()
                .map(d -> new DoctorResponse(d.getId(), d.getName(), d.getSpecialization()))
                .toList();
    }

    // Thêm dữ liệu mẫu nếu bảng còn trống
    @Bean
    CommandLineRunner seedDoctors() {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Doctor(null, "Trần Văn Bình", "Nội khoa", 10, "binh@hospital.vn", true));
                repository.save(new Doctor(null, "Lê Thị Hoa", "Nhi khoa", 7, "hoa@hospital.vn", true));
            }
        };
    }
}
