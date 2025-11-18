package com.example.demoapp.repository;
import com.example.demoapp.cloudvender;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface cloudvendoryrepo extends JpaRepository<cloudvender,String> {

    List<cloudvender> findByVendorId(String vendorId);
}
