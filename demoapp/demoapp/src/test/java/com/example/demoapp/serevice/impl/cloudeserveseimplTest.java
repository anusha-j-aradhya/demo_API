package com.example.demoapp.serevice.impl;

import com.example.demoapp.cloudvender;
import com.example.demoapp.repository.cloudvendoryrepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class cloudeserveseimplTest {

    @Mock
    private cloudvendoryrepo repository;

    @InjectMocks
    private cloudeserveseimpl cloudvenderservice;

    AutoCloseable closeable;

    cloudvender cloudvendor;

    @BeforeEach
    void setUp() {
        closeable = MockitoAnnotations.openMocks(this);
        cloudvendor = new cloudvender("1", "aws", "uk", "999999");
    }

    @AfterEach
    void tearDown() throws Exception {
        closeable.close();
    }

    @Test
    void createcloudvender() {
        when(repository.save(cloudvendor)).thenReturn(cloudvendor);

        String result = cloudvenderservice.createcloudvender(cloudvendor);

        assertThat(result).isEqualTo("created successfully");
        verify(repository, times(1)).save(cloudvendor);
    }

    @Test
    void updatecloudvender() {
        when(repository.findById("1")).thenReturn(Optional.of(cloudvendor));
        when(repository.save(cloudvendor)).thenReturn(cloudvendor);

        String result = cloudvenderservice.updatecloudvender(cloudvendor);

        assertThat(result).isEqualTo("updated successfully");
    }

    @Test
    void deletecloudvender() {
        when(repository.existsById("1")).thenReturn(true);

        String result = cloudvenderservice.deletecloudvender("1");

        assertThat(result).isEqualTo("deleted successfully");
        verify(repository).deleteById("1");
    }

    @Test
    void getcloudvenderById() {
        when(repository.findById("1")).thenReturn(Optional.of(cloudvendor));

        cloudvender result = cloudvenderservice.getcloudvenderById("1");

        assertThat(result).isNotNull();
        assertThat(result.getVendorName()).isEqualTo("aws");
    }

    @Test
    void getAllcloudvenders() {
        when(repository.findAll()).thenReturn(java.util.List.of(cloudvendor));

        assertThat(cloudvenderservice.getAllcloudvenders()).hasSize(1);
    }
}
