package com.rideeasy.easyride.booking;

import jakarta.validation.constraints.*;

public class CreateBookingRequest {
    @NotBlank
    private String vehicleType;

    @NotBlank
    private String driverOption; // self or driver

    @NotBlank
    private String pickupDate; // ISO date string

    @NotBlank
    private String returnDate; // ISO date string

    @NotBlank
    private String pickupLocation;

    @NotBlank
    private String customerName;

    @Pattern(regexp = "[0-9]{10}")
    private String phoneNumber;

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getDriverOption() {
        return driverOption;
    }

    public void setDriverOption(String driverOption) {
        this.driverOption = driverOption;
    }

    public String getPickupDate() {
        return pickupDate;
    }

    public void setPickupDate(String pickupDate) {
        this.pickupDate = pickupDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
