package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    public void saveApplication(
            String fullName, String gender, String dob, String fatherName, String motherName,
            String location, String address, String district, String state, String pincode,
            String jobRole, String company, String jobLocation, String jobType,
            MultipartFile marksheet, MultipartFile resume, MultipartFile aadhar
    ) throws IOException {
        // Ensure file processing is successful
        if (marksheet.isEmpty() || resume.isEmpty() || aadhar.isEmpty()) {
            throw new IOException("One or more files are empty.");
        }

        try {
            JobApplication application = new JobApplication();
            application.setFullName(fullName);
            application.setGender(gender);
            application.setDob(dob);
            application.setFatherName(fatherName);
            application.setMotherName(motherName);
            application.setLocation(location);
            application.setAddress(address);
            application.setDistrict(district);
            application.setState(state);
            application.setPincode(pincode);
            application.setJobRole(jobRole);
            application.setCompany(company);
            application.setJobLocation(jobLocation);
            application.setJobType(jobType);

            // Convert MultipartFile to byte array and save the files
            application.setMarksheet(marksheet.getBytes());
            application.setResume(resume.getBytes());
            application.setAadhar(aadhar.getBytes());

            // Save application to the database
            jobApplicationRepository.save(application);
        } catch (IOException e) {
            e.printStackTrace(); // Log file processing error
            throw new IOException("Error saving application files.", e);
        } catch (Exception e) {
            e.printStackTrace(); // Log any other general errors
            throw new RuntimeException("Error saving application data.", e);
        }
    }
}
