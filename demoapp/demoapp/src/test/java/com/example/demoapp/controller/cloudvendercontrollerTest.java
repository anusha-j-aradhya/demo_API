package com.example.demoapp.controller;

import com.example.demoapp.cloudvender;
import com.example.demoapp.serevice.cloudvenderservice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class cloudvendercontrollerTest {

    @Mock
    private cloudvenderservice cloudvenderservice;

    @InjectMocks
    private cloudvendercontroller controller;

    AutoCloseable autoClose;

    cloudvender vendor;

    @BeforeEach
    void setUp() {
        autoClose = MockitoAnnotations.openMocks(this);
        vendor = new cloudvender("1", "aws", "uk", "99999");
    }

    @Test
    void testGetVendorById_Found() {
        when(cloudvenderservice.getcloudvenderById("1")).thenReturn(vendor);

        ResponseEntity<Object> response = controller.getcloudvenderdetails("1");

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        verify(cloudvenderservice, times(1)).getcloudvenderById("1");
    }

    @Test
    void testGetVendorById_NotFound() {
        when(cloudvenderservice.getcloudvenderById("1")).thenReturn(null);

        ResponseEntity<Object> response = controller.getcloudvenderdetails("1");

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        verify(cloudvenderservice).getcloudvenderById("1");
    }

    @Test
    void testCreateVendor() {
        ResponseEntity<Object> response = controller.createcloudvenderdetails(vendor);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        verify(cloudvenderservice).createcloudvender(vendor);
    }

    @Test
    void testUpdateVendor() {
        ResponseEntity<Object> res = controller.updatecloudvenderdetails(vendor);

        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(cloudvenderservice).updatecloudvender(vendor);
    }

    @Test
    void testDeleteVendor() {
        ResponseEntity<Object> res = controller.deletcloudvenderdetails("1");

        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(cloudvenderservice).deletecloudvender("1");
    }
}
