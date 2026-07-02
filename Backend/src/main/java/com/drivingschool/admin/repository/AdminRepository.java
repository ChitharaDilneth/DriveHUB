package com.drivingschool.admin.repository;

import com.drivingschool.admin.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, String> {
    Admin findByUsername(String username);
    Admin findByEmail(String email);

    Admin findFirstByOrderByIdDesc();

    Admin findFirstByIdStartingWithOrderByIdDesc(String prefix);
}
