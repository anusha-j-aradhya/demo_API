package com.example.demoapp.serevice.impl;

import com.example.demoapp.cloudvender;
import com.example.demoapp.exception.cloudvenderexptionnotfound;
import com.example.demoapp.repository.cloudvendoryrepo;
import com.example.demoapp.serevice.cloudvenderservice;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class cloudeserveseimpl implements cloudvenderservice {

    private final cloudvendoryrepo cloudvendoryrepo;

    public cloudeserveseimpl(cloudvendoryrepo cloudvendoryrepo) {
        this.cloudvendoryrepo = cloudvendoryrepo;
    }

    @Override
    public String createcloudvender(cloudvender cloudvender) {
        cloudvendoryrepo.save(cloudvender);
        return "created successfully";
    }

    @Override
    public String updatecloudvender(cloudvender cloudvender) {
        cloudvendoryrepo.save(cloudvender);
        return "updated successfully";
    }

    @Override
    public String deletecloudvender(String cloudvenderId) {
        cloudvendoryrepo.deleteById(cloudvenderId);
        return "successfully deleted";
    }

    @Override

    public cloudvender getcloudvenderById(String cloudvenderId) {
        if(cloudvendoryrepo.findById(cloudvenderId).isEmpty())
            throw new cloudvenderexptionnotfound("cloudvender id not found or exist");
        return cloudvendoryrepo.findById(cloudvenderId).get();
    }

    @Override
    public List<cloudvender> getcloudvenders() {
        return cloudvendoryrepo.findAll();
    }

    @Override
    public List<cloudvender> getAllcloudvenders() {
        return cloudvendoryrepo.findAll();
    }
}
