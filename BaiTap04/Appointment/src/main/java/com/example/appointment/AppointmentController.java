package com.example.appointment;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {
    private final AppointmentRepository repository;
    private final RestTemplate restTemplate;

    public AppointmentController(AppointmentRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Appointment create(@RequestBody Appointment appointment) {
        if (appointment.getPatientId() == null || appointment.getDoctorId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Thiếu patientId hoặc doctorId");
        }

        checkExists("http://patient-service/api/v1/patients/" + appointment.getPatientId(),
                "Không tìm thấy bệnh nhân");
        checkExists("http://doctor-service/api/v1/doctors/" + appointment.getDoctorId(),
                "Không tìm thấy bác sĩ");

        appointment.setId(null);
        appointment.setStatus("PENDING");
        return repository.save(appointment);
    }

    private void checkExists(String url, String notFoundMessage) {
        try {
            restTemplate.getForObject(url, Object.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, notFoundMessage);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Service chưa sẵn sàng");
        }
    }
}
