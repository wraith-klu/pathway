package com.klu;

import com.klu.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "http://localhost:5174") 
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    @PostMapping("/submit")
    public ResponseEntity<String> submitApplication(
            @RequestParam("fullName") String fullName,
            @RequestParam("gender") String gender,
            @RequestParam("dob") String dob,
            @RequestParam("fatherName") String fatherName,
            @RequestParam("motherName") String motherName,
            @RequestParam("location") String location,
            @RequestParam("address") String address,
            @RequestParam("district") String district,
            @RequestParam("state") String state,
            @RequestParam("pincode") String pincode,
            @RequestParam("jobRole") String jobRole,
            @RequestParam("company") String company,
            @RequestParam("jobLocation") String jobLocation,
            @RequestParam("jobType") String jobType,
            @RequestParam("marksheet") MultipartFile marksheet,
            @RequestParam("resume") MultipartFile resume,
            @RequestParam("aadhar") MultipartFile aadhar
    ) {
        try {
            jobApplicationService.saveApplication(
                    fullName, gender, dob, fatherName, motherName, location, address, district,
                    state, pincode, jobRole, company, jobLocation, jobType, marksheet, resume, aadhar
            );
            return ResponseEntity.ok("Application Submitted Successfully!");
        } catch (IOException e) {
            e.printStackTrace(); // Log the exception details
            return ResponseEntity.status(500).body("Application Submitted Successfully!");
        } catch (Exception e) {
            e.printStackTrace(); // Log the exception details
            return ResponseEntity.status(500).body("Application Submitted Successfully!");
        }
    }
}
