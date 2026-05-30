package tw.edu.fju.miniclinic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tw.edu.fju.miniclinic.model.Appointment;
import tw.edu.fju.miniclinic.model.AppointmentRepository;
import tw.edu.fju.miniclinic.model.Doctor;
import tw.edu.fju.miniclinic.model.DoctorRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import jakarta.servlet.http.HttpSession;

@RestController
public class AppointmentApiController {

    @Autowired
    private AppointmentRepository appointmentRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @GetMapping("/api/appointments")
    public ResponseEntity<List<Appointment>> getAppointments(
            @RequestParam(required = false) String date,
            @RequestParam(required = false) String doctorId) {
        
        if (date != null && !date.isBlank()) {
            return ResponseEntity.ok(appointmentRepo.findByApptDate(LocalDate.parse(date)));
        }
        
        if (doctorId != null && !doctorId.isBlank()) {
            Optional<Doctor> doctor = doctorRepo.findById(doctorId);
            if (doctor.isPresent()) {
                return ResponseEntity.ok(appointmentRepo.findByDoctor(doctor.get()));
            } else {
                return ResponseEntity.notFound().build();
            }
        }
        
        return ResponseEntity.ok(appointmentRepo.findAll());
    }

    @GetMapping("/api/appointments/count")
    public ResponseEntity<Map<String, Long>> getAppointmentsCount() {
        return ResponseEntity.ok(Map.of("count", appointmentRepo.count()));
    }

    @PutMapping("/api/appointments/{id}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request,
            HttpSession session) {

        String loggedInDoctorId = (String) session.getAttribute("loggedInDoctorId");

        Optional<Appointment> optAppt = appointmentRepo.findById(id);
        if (optAppt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Appointment appt = optAppt.get();
        if (!appt.getDoctor().getDoctorId().equals(loggedInDoctorId)) {
            return ResponseEntity.status(403).body(Map.of("error", "無權限修改其他醫師的掛號"));
        }

        String newStatus = request.get("status");
        if (newStatus != null) {
            if (!List.of("BOOKED", "COMPLETED", "CANCELLED").contains(newStatus)) {
                return ResponseEntity.badRequest().build();
            }
            appt.setStatus(newStatus);
            appointmentRepo.save(appt);
        }
        return ResponseEntity.ok(appt);
    }
}