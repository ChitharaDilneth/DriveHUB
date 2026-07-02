package com.drivingschool.auth.security;

import com.drivingschool.admin.entity.Admin;
import com.drivingschool.admin.repository.AdminRepository;
import com.drivingschool.instructor.entity.Instructor;
import com.drivingschool.instructor.repository.InstructorRepository;
import com.drivingschool.student.entity.Student;
import com.drivingschool.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Try finding Admin by username or email
        Admin admin = adminRepository.findByUsername(username);
        if (admin == null) {
            admin = adminRepository.findByEmail(username);
        }
        if (admin != null) {
            return new User(username, admin.getPassword() != null ? admin.getPassword() : "",
                    Collections.singleton(new SimpleGrantedAuthority("ROLE_ADMIN")));
        }

        // Try finding Student by email or username
        Student student = studentRepository.findByEmail(username);
        if (student == null) {
            student = studentRepository.findByUsername(username);
        }
        if (student != null) {
            return new User(username, student.getPassword() != null ? student.getPassword() : "",
                    Collections.singleton(new SimpleGrantedAuthority("ROLE_STUDENT")));
        }

        // Try finding Instructor by email or username
        Instructor instructor = instructorRepository.findByEmail(username);
        if (instructor == null) {
            instructor = instructorRepository.findByUsername(username);
        }
        if (instructor != null) {
            return new User(username, instructor.getPassword() != null ? instructor.getPassword() : "",
                    Collections.singleton(new SimpleGrantedAuthority("ROLE_INSTRUCTOR")));
        }

        throw new UsernameNotFoundException("User not found with username/email: " + username);
    }
}
