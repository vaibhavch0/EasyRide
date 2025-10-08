package com.rideeasy.easyride.booking;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "bookings")
public class Booking {
    @Id
    private String id;
    private String vehicleType;
    private String driverOption;
    private String pickupDate;
    private String returnDate;
    private String pickupLocation;
    private String customerName;
    private String phoneNumber;
    private Integer driverSurchargeTotal;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public Integer getDriverSurchargeTotal() {
        return driverSurchargeTotal;
    }

    public void setDriverSurchargeTotal(Integer driverSurchargeTotal) {
        this.driverSurchargeTotal = driverSurchargeTotal;
    }
}
