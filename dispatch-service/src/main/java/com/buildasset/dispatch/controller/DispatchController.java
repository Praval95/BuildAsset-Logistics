	package com.buildasset.dispatch.controller;
	
	import java.util.List;
	
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;
	
	import com.buildasset.dispatch.entity.Dispatch;
	import com.buildasset.dispatch.service.DispatchService;
	
	import jakarta.validation.Valid;
	
	@RestController
	@RequestMapping("/dispatch")
	public class DispatchController {
	
	    private final DispatchService service;
	
	    public DispatchController(DispatchService service) {
	        this.service = service;
	    }
	
	    @PostMapping
	    public ResponseEntity<Dispatch> createDispatch(
	            @Valid @RequestBody Dispatch dispatch) {
	        return ResponseEntity.ok(service.saveDispatch(dispatch));
	    }
	
	    @GetMapping
	    public ResponseEntity<List<Dispatch>> getAllDispatches() {
	        return ResponseEntity.ok(service.getAllDispatches());
	    }
	
	    @GetMapping("/{id}")
	    public ResponseEntity<Dispatch> getDispatchById(
	            @PathVariable Long id) {
	
	        Dispatch dispatch = service.getDispatchById(id);
	
	        if (dispatch == null) {
	            return ResponseEntity.notFound().build();
	        }
	
	        return ResponseEntity.ok(dispatch);
	    }
	
	    @PutMapping("/{id}")
	    public ResponseEntity<Dispatch> updateDispatch(
	            @PathVariable Long id,
	            @Valid @RequestBody Dispatch dispatch) {
	
	        Dispatch updated = service.updateDispatch(id, dispatch);
	
	        if (updated == null) {
	            return ResponseEntity.notFound().build();
	        }
	
	        return ResponseEntity.ok(updated);
	    }
	
	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteDispatch(
	            @PathVariable Long id) {
	
	        boolean deleted = service.deleteDispatch(id);
	
	        if (!deleted) {
	            return ResponseEntity.notFound().build();
	        }
	
	        return ResponseEntity.ok("Dispatch deleted successfully");
	    }
	}