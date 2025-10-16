package com.example.classcount;

import com.example.classcount.entity.Classroom;
import com.example.classcount.entity.User;
import com.example.classcount.repository.ClassroomRepository;
import com.example.classcount.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ClassroomRepository classroomRepository;

    public DataLoader(UserRepository userRepository, PasswordEncoder passwordEncoder, ClassroomRepository classroomRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.classroomRepository = classroomRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1️⃣ Create default admin user if not exists
        if (userRepository.findByUsername("admin").isEmpty()) {
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setRole("ADMIN"); // or "ROLE_ADMIN" if using Spring Security roles
            userRepository.save(adminUser);
            System.out.println("Default admin user created.");
        }

        // 2️⃣ Create 8 classrooms if they do not exist
        List<String> classroomNames = List.of(
                "1st Year Sec A", "1st Year Sec B",
                "2nd Year Sec A", "2nd Year Sec B",
                "3rd Year Sec A", "3rd Year Sec B",
                "4th Year Sec A", "4th Year Sec B"
        );

        for (String year : classroomNames) {
            if (classroomRepository.findByYear(year).isEmpty()) {
                Classroom classroom = new Classroom();
                classroom.setYear(year);
                classroomRepository.save(classroom);
                System.out.println("Created classroom: " + year);
            }
        }
    }
}
