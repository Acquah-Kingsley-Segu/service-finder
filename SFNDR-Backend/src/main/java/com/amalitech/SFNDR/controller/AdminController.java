package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.dto.UserDto;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.entity.enums.ProviderStatus;
import com.amalitech.SFNDR.payload.ProApplicationDecisionRequest;
import com.amalitech.SFNDR.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


/**
 * Controller class for handling administrative operations related to users.
 * This class provides endpoints for retrieving, updating, deleting, suspending, and activating users.
 * It interacts with the {@link com.amalitech.SFNDR.service.AdminService} to perform these operations.
 *

 */
@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @GetMapping("/users/all")
    public List<User> getAllUsers(
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) Boolean suspended) {

        if (active == null && suspended == null) {
            return adminService.getAllUsers();
        }

        List<User> users = new ArrayList<>();

        if (Boolean.TRUE.equals(active)) {
            users.addAll(adminService.getActiveUsers());
        } else if (Boolean.FALSE.equals(active)) {
            users.addAll(adminService.getInactiveUsers());
        }

        if (Boolean.TRUE.equals(suspended)) {
            users.addAll(adminService.getSuspendedUsers());
        } else if (Boolean.FALSE.equals(suspended)) {
            users.addAll(adminService.getNonSuspendedUsers());
        }

        return users;
    }



    @GetMapping("/users")
    public ResponseEntity<User> getUserByParams(
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String uuid) {

        User user = null;

        if (id != null) {
            user = adminService.getUserById(id);
        } else if (email != null) {
            user = adminService.getUserByEmail(email);
        } else if (uuid != null) {
            user = adminService.getUserByUuid(uuid);
        } else {
            return ResponseEntity.badRequest().build();
        }

        if (user != null) {
            if (name != null && !name.equals(user.getName())) {
                return ResponseEntity.notFound().build();
            }

            if (email != null && !email.equals(user.getEmail())) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(user);
        }

        return ResponseEntity.notFound().build();
    }
//    @PatchMapping("/users/update/{userId}")
//    public ResponseEntity<UserDto> updateUser(@PathVariable Integer userId, @RequestBody UserDto updatedUser) {
//        UserDto user = adminService.updateUser(userId, updatedUser);
//
//        if (user != null) {
//            return new ResponseEntity<>(user, HttpStatus.OK);
//        } else {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer userId) {
        boolean deleted = adminService.deleteUser(userId);

        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/users/suspend/{userId}")
    public ResponseEntity<Void> suspendUser(@PathVariable Integer userId) {
        boolean suspended = adminService.suspendUser(userId);

        if (suspended) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/users/activate/{userId}")
    public ResponseEntity<Void> activateUser(@PathVariable Integer userId) {
        boolean activated = adminService.activateUser(userId);

        if (activated) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/users/pros")
    public ResponseEntity<Response> getAllPros(){
        return adminService.getAllProviders();
    }

    @GetMapping("/users/pros/search")
    public ResponseEntity<Response> searchForPros(
                                                  @RequestParam(required = false) String businessName,
                                                  @RequestParam(required = false) ProjectCategories category,
                                                  @RequestParam(required = false) String name){
        return adminService.searchForPros(businessName, category, name);
    }

    @GetMapping("/users/pros/search/status")
    public ResponseEntity<Response> getProsByStatus(@RequestParam(required = true) ProviderStatus value){
        return adminService.getProsByStatus(value);
    }

    @GetMapping("/users/pros/review")
    public ResponseEntity<Response> reviewProApplication(@RequestParam(required = true) String providerUuid){
        return adminService.reviewProApplication(providerUuid);
    }

    @PutMapping("/users/pros/review/approve")
    public ResponseEntity<Response> proApplicationDecision(@RequestBody ProApplicationDecisionRequest adminDecision){
        return adminService.setProReviewApplicationStatus(adminDecision.getProviderUuid(), adminDecision.getStatus());
    }

    @PutMapping("/users/pros/suspend")
    public ResponseEntity<Response> suspendProAccount(@RequestParam String providerUuid){
        return adminService.suspendPro(providerUuid);
    }
}
