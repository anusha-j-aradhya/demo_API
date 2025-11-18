package com.example.demoapp.repository;

import com.example.demoapp.cloudvender;
import com.example.demoapp.repository.cloudvendoryrepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class cloudvenderrepositorytest {

    @Autowired
    private cloudvendoryrepo cloudvenderrepo;

    private cloudvender cloudvender;

    @BeforeEach
    void setup() {
        cloudvender = new cloudvender("1","flipcart","usa","ffffff");
        cloudvenderrepo.save(cloudvender);
    }

    @AfterEach
    void tearDown() {
        cloudvenderrepo.deleteAll();
    }

    @Test
    void testFindByVendorId_found() {
        List<cloudvender> cloudvenderList = cloudvenderrepo.findByVendorId("1");

        assertThat(cloudvenderList).isNotEmpty();
        assertThat(cloudvenderList.get(0).getVendorId()).isEqualTo(cloudvender.getVendorId());
        assertThat(cloudvenderList.get(0).getVendorName()).isEqualTo(cloudvender.getVendorName());
    }

    //failure test
    @Test
    void testFindByVendorId_notfound() {
        List<cloudvender> cloudvenderList = cloudvenderrepo.findByVendorId("1");
        assertThat(cloudvenderList.isEmpty()).isTrue();
    }
}
