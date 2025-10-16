package guru;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import guru.model.Doctor;
import guru.model.Doctor.Status;
import guru.model.HealthMenus;
import guru.model.HealthRoles;
import guru.model.HealthUser;
import guru.repository.HealthDoctorRepository;
import guru.repository.HealthMenusRepository;
import guru.repository.HealthRolesRepository;
import guru.repository.HealthUsersRepository;

@SpringBootApplication
public class HealthCareApplication {

	public static void main(String[] args) {
		SpringApplication.run(HealthCareApplication.class, args);
	}

    @Bean
    CommandLineRunner seedInitialData(
            HealthUsersRepository users,
            HealthDoctorRepository doctors,
            HealthMenusRepository menus,
            HealthRolesRepository roles
    ) {
        return args -> {
            if (users.count() == 0) {
                HealthUser admin = new HealthUser();
                admin.setFullname("Admin User");
                admin.setEmail("admin@health.local");
                admin.setRole(1);
                admin.setPassword("123456789");
                users.save(admin);

                HealthUser doctorUser = new HealthUser();
                doctorUser.setFullname("Dr. John Smith");
                doctorUser.setEmail("dr.john@health.local");
                doctorUser.setRole(2);
                doctorUser.setPassword("123456789");
                users.save(doctorUser);

                HealthUser patientUser = new HealthUser();
                patientUser.setFullname("Jane Doe");
                patientUser.setEmail("jane.doe@health.local");
                patientUser.setRole(3);
                patientUser.setPassword("123456789");
                users.save(patientUser);
            }

            if (menus.count() == 0) {
                HealthMenus m1 = new HealthMenus(); m1.setMid(1L); m1.setMenu("Patient Dashboard"); m1.setMicon("patient.jpg");
                HealthMenus m2 = new HealthMenus(); m2.setMid(2L); m2.setMenu("Book Appointment"); m2.setMicon("bookappointment.jpg");
                HealthMenus m3 = new HealthMenus(); m3.setMid(3L); m3.setMenu("My Appointments"); m3.setMicon("medicalappiontment.png");
                HealthMenus m4 = new HealthMenus(); m4.setMid(4L); m4.setMenu("Medical Records"); m4.setMicon("medical-prescription.png");
                HealthMenus m5 = new HealthMenus(); m5.setMid(5L); m5.setMenu("Admin Dashboard"); m5.setMicon("admin.jpg");
                HealthMenus m6 = new HealthMenus(); m6.setMid(6L); m6.setMenu("Doctor Dashboard"); m6.setMicon("doctor.jpg");
                HealthMenus m7 = new HealthMenus(); m7.setMid(7L); m7.setMenu("Add Doctor"); m7.setMicon("add.jpg");
                menus.save(m1); menus.save(m2); menus.save(m3); menus.save(m4); menus.save(m5); menus.save(m6); menus.save(m7);

                // Roles: 1=Admin, 2=Doctor, 3=Patient
                roles.save(createRole(1, m5));
                roles.save(createRole(1, m6));
                roles.save(createRole(1, m7));
                roles.save(createRole(2, m6));
                roles.save(createRole(2, m3));
                roles.save(createRole(2, m4));
                roles.save(createRole(3, m1));
                roles.save(createRole(3, m2));
                roles.save(createRole(3, m3));
                roles.save(createRole(3, m4));
            }

            if (doctors.count() == 0) {
                doctors.save(new Doctor(
                        "Dr. John Smith", "Cardiology", "john.smith@hospital.com", "9876543210",
                        "123 Heart St, Med City", "Cardiology", 12, Status.AVAILABLE));
                doctors.save(new Doctor(
                        "Dr. Emily Brown", "Dermatology", "emily.brown@hospital.com", "9876543211",
                        "45 Skin Ave, Med City", "Dermatology", 8, Status.NOT_AVAILABLE));
                doctors.save(new Doctor(
                        "Dr. Michael Lee", "Orthopedics", "michael.lee@hospital.com", "9876543212",
                        "78 Bone Rd, Med City", "Orthopedics", 15, Status.AVAILABLE));
                doctors.save(new Doctor(
                        "Dr. Sarah Johnson", "Pediatrics", "sarah.johnson@hospital.com", "9876543213",
                        "90 Kids Blvd, Med City", "Pediatrics", 10, Status.AVAILABLE));
                doctors.save(new Doctor(
                        "Dr. Raj Patel", "General Medicine", "raj.patel@hospital.com", "9876543214",
                        "11 Health Ln, Med City", "General Medicine", 9, Status.AVAILABLE));
            }
        };
    }

    private static HealthRoles createRole(int role, HealthMenus menu) {
        HealthRoles r = new HealthRoles();
        r.setRole(role);
        r.setMenus(menu);
        return r;
    }
}
