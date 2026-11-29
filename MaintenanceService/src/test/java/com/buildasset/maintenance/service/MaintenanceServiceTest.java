
package com.buildasset.maintenance.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.buildasset.maintenance.entity.Maintenance;
import com.buildasset.maintenance.repository.MaintenanceRepository;

@ExtendWith(MockitoExtension.class)
class MaintenanceServiceTest {

    @Mock
    private MaintenanceRepository repository;

    @InjectMocks
    private MaintenanceService service;

    private Maintenance maintenance;

    @BeforeEach
    void setUp() {
        maintenance = new Maintenance();
        maintenance.setEquipmentId(2L);
        maintenance.setMaintenanceType("PREVENTIVE");
        maintenance.setScheduledDate(LocalDate.now().plusDays(5));
        maintenance.setStatus("PENDING");
        maintenance.setTechnicianName("Ravi");
    }

    @Test
    void testSaveMaintenance() {
        when(repository.save(any(Maintenance.class)))
                .thenReturn(maintenance);

        Maintenance result = service.saveMaintenance(maintenance);

        assertNotNull(result);
        assertEquals(2L, result.getEquipmentId());
        assertEquals("PREVENTIVE", result.getMaintenanceType());

        verify(repository, times(1)).save(maintenance);
    }

    @Test
    void testInvalidEquipmentId() {
        maintenance.setEquipmentId(-5L);

        assertThrows(IllegalArgumentException.class,
                () -> service.saveMaintenance(maintenance));

        verify(repository, never()).save(any(Maintenance.class));
    }

    @Test
    void testMissingMaintenanceType() {
        maintenance.setMaintenanceType("");

        assertThrows(IllegalArgumentException.class,
                () -> service.saveMaintenance(maintenance));

        verify(repository, never()).save(any(Maintenance.class));
    }

    @Test
    void testPastScheduledDate() {
        maintenance.setScheduledDate(LocalDate.now().minusDays(1));

        assertThrows(IllegalArgumentException.class,
                () -> service.saveMaintenance(maintenance));

        verify(repository, never()).save(any(Maintenance.class));
    }

    @Test
    void testGetMaintenanceById() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(maintenance));

        Maintenance result = service.getMaintenanceById(1L);

        assertNotNull(result);
        assertEquals(2L, result.getEquipmentId());
    }

    @Test
    void testCompleteMaintenance() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(maintenance));

        when(repository.save(any(Maintenance.class)))
                .thenReturn(maintenance);

        Maintenance result = service.completeMaintenance(1L);

        assertEquals("COMPLETED", result.getStatus());
        assertEquals(LocalDate.now(), result.getCompletedDate());
    }

    @Test
    void testDeleteMaintenance() {
        when(repository.existsById(1L)).thenReturn(true);

        boolean result = service.deleteMaintenance(1L);

        assertTrue(result);
        verify(repository, times(1)).deleteById(1L);
    }
}
