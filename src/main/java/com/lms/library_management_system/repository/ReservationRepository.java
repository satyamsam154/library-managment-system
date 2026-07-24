package com.lms.library_management_system.repository;


import com.lms.library_management_system.entity.Reservation;
import com.lms.library_management_system.entity.User;
import com.lms.library_management_system.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUser(User user);

    List<Reservation> findByStatus(ReservationStatus status);

    List<Reservation> findByBookId(Long bookId);

}