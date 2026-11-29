
package com.buildasset.maintenance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.buildasset.maintenance.entity.Maintenance;

@Repository
public interface MaintenanceRepository
        extends JpaRepository<Maintenance, Long> {
}
