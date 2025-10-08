package com.rideeasy.easyride.booking;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // CREATE BOOKING
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody CreateBookingRequest request) {
        try {
            // Validate vehicle type
            if (request.getVehicleType() == null || request.getVehicleType().isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vehicle type is required");
            }

            // Validate driver option
            if (request.getDriverOption() == null || request.getDriverOption().isEmpty()) {
                request.setDriverOption("self"); // default to self-drive
            }

            // Determine vehicle and driver per day cost
            int vehiclePerDay = switch (request.getVehicleType()) {
                case "economy" -> 1500;
                case "premium" -> 2500;
                case "bike" -> 800;
                default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid vehicle type");
            };

            int driverPerDay = switch (request.getVehicleType()) {
                case "economy" -> request.getDriverOption().equals("driver") ? 200 : 0;
                case "premium" -> request.getDriverOption().equals("driver") ? 400 : 0;
                case "bike" -> 0;
                default -> 0;
            };

            int days = Math.max(1, diffInDays(request.getPickupDate(), request.getReturnDate()));
            int driverTotal = driverPerDay * days;
            int vehicleTotal = vehiclePerDay * days;
            int totalAmount = vehicleTotal + driverTotal;

            // Save booking
            Booking booking = new Booking();
            booking.setVehicleType(request.getVehicleType());
            booking.setDriverOption(request.getDriverOption());
            booking.setPickupDate(request.getPickupDate());
            booking.setReturnDate(request.getReturnDate());
            booking.setPickupLocation(request.getPickupLocation());
            booking.setCustomerName(request.getCustomerName());
            booking.setPhoneNumber(request.getPhoneNumber());
            booking.setDriverSurchargeTotal(driverTotal);
            booking.setDays(days);
            booking.setVehiclePerDay(vehiclePerDay);
            booking.setVehicleTotal(vehicleTotal);
            booking.setDriverPerDay(driverPerDay);
            booking.setTotalAmount(totalAmount);

            Booking saved = bookingRepository.save(booking);

            BookingResponse response = new BookingResponse();
            response.setStatus("ok");
            response.setMessage("Booking saved with id " + saved.getId());
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (DateTimeParseException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid date format. Use YYYY-MM-DD");
        } catch (Exception e) {
            // Catch-all for unexpected errors
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to create booking: " + e.getMessage());
        }
    }

    // GET ALL BOOKINGS
    @GetMapping
    public List<Booking> listBookings() {
        return bookingRepository.findAll();
    }

    // DELETE BOOKING
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable("id") String id) {
        if (!bookingRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        bookingRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // HELPER: calculate days between two ISO dates
    private int diffInDays(String startIso, String endIso) {
        LocalDate s = LocalDate.parse(startIso);
        LocalDate e = LocalDate.parse(endIso);
        long d = ChronoUnit.DAYS.between(s, e);
        if (d < 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Return date must be after pickup date");
        return (int) d;
    }
}
