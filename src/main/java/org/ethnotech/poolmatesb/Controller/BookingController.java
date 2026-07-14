package org.ethnotech.poolmatesb.Controller;

import org.ethnotech.poolmatesb.Entiity.BookingEntity;
import org.ethnotech.poolmatesb.Entiity.RideEntity;
import org.ethnotech.poolmatesb.Service.BookingSevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookingController {
    @Autowired
    private BookingSevice service;

    @PostMapping("/BookRide")
    public String BookRide(@RequestBody BookingEntity e){
        return service.BookRide(e);
    }
    @GetMapping("/myRides/{userId}")
    public BookingEntity getById(@PathVariable int userId) {
        return service.getByUserId(userId);
    }
    @DeleteMapping("/deleteBooking/{id}")
    public String deleteBooking(@PathVariable Long id){
        return service.deleteBooking(id);
    }

}
