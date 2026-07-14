package org.ethnotech.poolmatesb.Controller;

import org.ethnotech.poolmatesb.Entiity.RideEntity;
import org.ethnotech.poolmatesb.Entiity.UserEntity;
import org.ethnotech.poolmatesb.Service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RideController {
    @Autowired
    private RideService service;
    
    @PostMapping("/offerRide")
    public RideEntity offerRide(@RequestBody RideEntity e){
        return service.offerRide(e);
    }
    @GetMapping("/getAllRides")
    public List<RideEntity> getAllRides(){
        return service.getAllRides();
    }
    @GetMapping("/getById/{driverId}")
    public RideEntity getById(@PathVariable int driverId){
        return service.getById(driverId);
    }
    @PutMapping("/editRide")
    public String editRide(@RequestBody RideEntity e){
        return service.editRide(e);
    }

    @DeleteMapping("/deleteRide/{id}")
    public String deleteRide(@PathVariable Long id){
        return service.deleteRide(id);
    }
}
