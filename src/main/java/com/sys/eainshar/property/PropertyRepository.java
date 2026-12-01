package com.sys.eainshar.property;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface PropertyRepository extends JpaRepository<Property, UUID>, JpaSpecificationExecutor<Property> {
    List<Property> findByTownshipIgnoreCaseAndIsAvailableTrue(String township);
    List<Property> findByPropertyTypeAndMonthlyRentLessThanEqual(Property.PropertyType type, BigDecimal maxRent);
}
