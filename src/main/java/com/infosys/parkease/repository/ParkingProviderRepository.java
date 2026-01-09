package com.infosys.parkease.repository;

import com.infosys.parkease.entity.ParkingProvider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingProviderRepository extends JpaRepository<ParkingProvider, Long> {
}
