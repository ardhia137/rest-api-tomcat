package com.example.rest_api_tomcat.controller;

import com.example.rest_api_tomcat.model.RefJenisNotif;
import com.example.rest_api_tomcat.repository.RefJenisNotifRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;
 
import java.util.List;


@RestController
@RequestMapping("/api/ref-notif")

public class RefJenisNotifController {
    private final RefJenisNotifRepository repo;

    public RefJenisNotifController(RefJenisNotifRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRefJenisNotif() {
        List<RefJenisNotif> products = repo.findAll();

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("data", products);

        return ResponseEntity.ok(response);
    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Map<String, Object>> getProductById(@PathVariable Long id) {
//        Product product = repo.findById(id);
//        if (product == null) {
//            Map<String, Object> errorResponse = new HashMap<>();
//            errorResponse.put("status", "error");
//            errorResponse.put("message", "Product not found");
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
//        }
//        Map<String, Object> response = new HashMap<>();
//        response.put("status", "success");
//        response.put("data", product);
//        return ResponseEntity.ok(response);
//    }
    @PostMapping
    public ResponseEntity<Map<String, Object>> createProduct(@RequestBody RefJenisNotif refJenisNotif) {
        Long newId = repo.save(refJenisNotif);

        Map<String, Object> response = new HashMap<>();

        if (newId != null) {
            response.put("status", "success");
            response.put("message", "Product created successfully");
            response.put("newId", newId);
        } else {
            response.put("status", "error");
            response.put("message", "Failed to create product");
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateProduct(@PathVariable Long id, @RequestBody RefJenisNotif refJenisNotif) {
        int result = repo.update(id, refJenisNotif);
        Map<String, Object> response = new HashMap<>();

        if (result == 1) {
            response.put("status", "success");
            response.put("message", "Product updated successfully");
        } else {
            response.put("status", "error");
            response.put("message", "Failed to update product");
        }
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            int result = repo.delete(id);

            if (result == 1) {
                response.put("status", "success");
                response.put("message", "Data deleted");
            } else {
                response.put("status", "error");
                response.put("message", "Delete failed");
            }
        } catch (Exception e) {
            System.out.println("Controller DELETE error: " + e.getMessage());
            e.printStackTrace();

            response.put("status", "error");
            response.put("message", e.getMessage());
        }

        return ResponseEntity.ok(response);
    }



}
