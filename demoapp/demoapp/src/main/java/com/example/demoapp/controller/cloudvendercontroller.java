package com.example.demoapp.controller;

import com.example.demoapp.cloudvender;
import com.example.demoapp.response.responsecontroller;
import com.example.demoapp.serevice.cloudvenderservice;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/cloudvender")
@CrossOrigin

public class cloudvendercontroller {

    private final cloudvenderservice cloudvenderservice;

    public cloudvendercontroller(cloudvenderservice cloudVenderService) {
        this.cloudvenderservice = cloudVenderService;
    }

    @GetMapping("/{vendorId}")
    @ApiOperation(value ="clode vender Id" ,notes="cloud vender note",response=ResponseEntity.class)
    public ResponseEntity<Object> getCloudVenderById(@PathVariable String vendorId) {
        cloudvender vendor = cloudvenderservice.getcloudvenderById(vendorId);

        if (vendor == null) {
            return responsecontroller.responseObject("Vendor Not Found", HttpStatus.NOT_FOUND, null);
        }

        return responsecontroller.responseObject("Vendor retrieved successfully", HttpStatus.OK, vendor);
    }

    @GetMapping("/all")
    public ResponseEntity<Object> getAllCloudVenders() {
        List<cloudvender> list = cloudvenderservice.getcloudvenders();
        return responsecontroller.responseObject("All vendors", HttpStatus.OK, list);
    }

    @PostMapping
    public ResponseEntity<Object> createCloudVender(@RequestBody cloudvender cloudVender) {
        cloudvenderservice.createcloudvender(cloudVender);
        return responsecontroller.responseObject("Created Successfully", HttpStatus.CREATED, cloudVender);
    }

    @PutMapping
    public ResponseEntity<Object> updateCloudVender(@RequestBody cloudvender cloudVender) {
        cloudvenderservice.updatecloudvender(cloudVender);
        return responsecontroller.responseObject("Updated Successfully", HttpStatus.OK, cloudVender);
    }

    @DeleteMapping("/{vendorId}")
    public ResponseEntity<Object> deleteCloudVender(@PathVariable String vendorId) {
        cloudvenderservice.deletecloudvender(vendorId);
        return responsecontroller.responseObject("Deleted Successfully", HttpStatus.OK, vendorId);
    }
}
