package com.drivingschool.student.entity;

import com.drivingschool.common.entity.Person;
import com.drivingschool.payment.entity.LicenseCategory;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Student extends Person {
    private String nic;
    private String dateOfBirth;
    @Column(columnDefinition = "TEXT")
    private String address;
    @Column(columnDefinition = "TEXT")
    private String medicalNotes;
    @jakarta.persistence.Convert(converter = com.drivingschool.payment.entity.LicenseCategoryConverter.class)
    @jakarta.persistence.Column(name = "license_category")
    private java.util.Set<LicenseCategory> licenseCategories;
    private String enrolledDate;
    private String status;

    @Enumerated(EnumType.STRING)
    private TrainingPhase trainingPhase;
    private String packageId;
}

