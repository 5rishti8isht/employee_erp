package org.example.employee_erp.controller;

import org.example.employee_erp.model.Employee;
import org.example.employee_erp.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final String upLoadDir="uploads/";

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
        try{
            Files.createDirectories(Paths.get(upLoadDir));
        }catch (Exception e){
            throw new RuntimeException("unable to create uploads folder");
        }
    }
    @GetMapping
    public List<Employee> getAllEMEmployees(){
        return employeeRepository.findAll();
    }
    @PostMapping
    public  Employee addEmployee(
            @RequestParam String name,
            @RequestParam String address,
            @RequestParam String email,
            @RequestParam String mobile,
            @RequestParam(required = false) MultipartFile image
    )throws IOException{
        Employee employee=new Employee();
        employee.setName(name);
        employee.setAddress(address);
        employee.setEmail(email);
        employee.setMobile(mobile);
        if(image!=null && !image.isEmpty()){
            String originalFilename=image.getOriginalFilename();
            String extension="";
            if(originalFilename!=null && originalFilename.contains(".")){
                extension=originalFilename.substring((originalFilename.lastIndexOf(".")));
            }
            String imageName= UUID.randomUUID()+extension;
            Path imagePath=Paths.get(upLoadDir+imageName);
            Files.copy(image.getInputStream(),imagePath, StandardCopyOption.REPLACE_EXISTING);
            employee.setImage(imageName);
        }
        return employeeRepository.save(employee);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id){

        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Employee not found"));
        if(employee.getImage()!=null){
            try{
                Files.delete(Paths.get(upLoadDir+employee.getImage()));
            }catch (IOException exception) {
                System.out.println("Image not Deleted");
            }
        }
        employeeRepository.deleteById(id);
        return ResponseEntity.ok().body("Employee deleted");


    }
}