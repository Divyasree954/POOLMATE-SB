package org.ethnotech.poolmatesb.Repo;

import org.ethnotech.poolmatesb.Entiity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepo extends JpaRepository<BookingEntity,Long> {

public BookingEntity findByUserId(int userId);
}
