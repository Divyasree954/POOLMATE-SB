package org.ethnotech.poolmatesb.Repo;

import org.ethnotech.poolmatesb.Entiity.RideEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepo extends JpaRepository<RideEntity,Long> {
  public RideEntity findById(int driverId);

}
