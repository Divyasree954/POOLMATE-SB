package org.ethnotech.poolmatesb.Service;

import org.ethnotech.poolmatesb.Entiity.RideEntity;
import org.ethnotech.poolmatesb.Repo.RideRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {

    @Autowired
    private RideRepo repo;

    public RideEntity offerRide(RideEntity e){
        e.setAvailableSeats(e.getTotalSeats());
       return repo.save(e);
    }
    public List<RideEntity> getAllRides(){
        return repo.findAll();
    }
    public RideEntity getById(int driverId){
        return repo.findById(driverId);
    }
    public String editRide(RideEntity e){
       RideEntity existing=repo.findById(e.getDriverId());
       existing.setRideTime(e.getRideTime());
       existing.setRideDate(e.getRideDate());
       existing.setDestination(e.getDestination());
       existing.setSource(e.getSource());
       repo.save(existing);
       return "updated successfully";
    }
    public String deleteRide(Long id){
        repo.deleteById(id);
        return "deleted successfully";

    }
}
