package com.drivingschool.payment.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.HashSet;

@Converter
public class LicenseCategoryConverter implements AttributeConverter<Set<LicenseCategory>, String> {

    @Override
    public String convertToDatabaseColumn(Set<LicenseCategory> attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return null;
        }
        return attribute.stream()
                .map(Enum::name)
                .collect(Collectors.joining(","));
    }

    @Override
    public Set<LicenseCategory> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.trim().isEmpty()) {
            return new HashSet<>();
        }
        return Arrays.stream(dbData.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(LicenseCategory::valueOf)
                .collect(Collectors.toCollection(java.util.LinkedHashSet::new));
    }
}
