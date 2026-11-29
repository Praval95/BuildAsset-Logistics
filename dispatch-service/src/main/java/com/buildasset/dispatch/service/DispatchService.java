package com.buildasset.dispatch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.dispatch.entity.Dispatch;
import com.buildasset.dispatch.repository.DispatchRepository;

@Service
public class DispatchService {

    private final DispatchRepository repository;

    public DispatchService(DispatchRepository repository) {
        this.repository = repository;
    }

    public Dispatch saveDispatch(Dispatch dispatch) {
        if (dispatch.getStatus() == null) {
            dispatch.setStatus("PENDING");
        }
        return repository.save(dispatch);
    }

    public List<Dispatch> getAllDispatches() {
        return repository.findAll();
    }

    public Dispatch getDispatchById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Dispatch updateDispatch(Long id, Dispatch dispatch) {
        Dispatch existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setRentalId(dispatch.getRentalId());
        existing.setEquipmentId(dispatch.getEquipmentId());
        existing.setSiteLocation(dispatch.getSiteLocation());
        existing.setDispatchDate(dispatch.getDispatchDate());
        existing.setDeliveryDate(dispatch.getDeliveryDate());
        existing.setStatus(dispatch.getStatus());
        existing.setDriverName(dispatch.getDriverName());

        return repository.save(existing);
    }

    public boolean deleteDispatch(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}