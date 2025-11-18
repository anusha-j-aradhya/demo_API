package com.example.demoapp.serevice;

import com.example.demoapp.cloudvender;

import java.util.List;

public interface cloudvenderservice {
    public String createcloudvender(cloudvender cloudvender);
    public String updatecloudvender(cloudvender cloudvender);
    public String deletecloudvender(String cloudvenderId);
    public cloudvender getcloudvenderById(String cloudvenderId);
    public List<cloudvender> getcloudvenders();

    List<cloudvender> getAllcloudvenders();
}
