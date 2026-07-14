package org.ethnotech.poolmatesb.Service;

import org.ethnotech.poolmatesb.Entiity.BookingEntity;
import org.ethnotech.poolmatesb.Entiity.RideEntity;
import org.ethnotech.poolmatesb.Repo.BookingRepo;
import org.ethnotech.poolmatesb.Repo.RideRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingSevice {
    @Autowired
    private BookingRepo repo;
    @Autowired
    private RideRepo Rrepo;
    public String BookRide(BookingEntity e){
        RideEntity existing=Rrepo.findById(e.getId()).orElse(null);
        if(existing==null){
            return "ride not found";
        }
        if(existing.getAvailableSeats()<e.getSeatsBooked()){
            return "seats not available";
        }
        existing.setAvailableSeats(existing.getAvailableSeats()-e.getSeatsBooked());
        Rrepo.save(existing);
        repo.save(e);
        return "Ride Booked successfully";

    }
    public BookingEntity getByUserId(int userId){
        return repo.findByUserId(userId);
    }
    public String deleteBooking(Long id){
        BookingEntity existing=repo.findById(id).orElse(null);
        if(existing==null){
            return "Booking not found";
        }
        RideEntity ride=Rrepo.findById(existing.getId()).orElse(null);
        if(ride!=null) {
            ride.setAvailableSeats(ride.getAvailableSeats() + existing.getSeatsBooked());
            Rrepo.save(ride);
        }
        repo.deleteById(id);
        return "deleted successfully";
    }

}
