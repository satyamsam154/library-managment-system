package com.lms.library_management_system.repository;


import com.lms.library_management_system.entity.BorrowRecord;
import com.lms.library_management_system.entity.User;
import com.lms.library_management_system.enums.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    List<BorrowRecord> findByUser(User user);

    List<BorrowRecord> findByStatus(BorrowStatus status);

    List<BorrowRecord> findByUserAndStatus(User user, BorrowStatus status);

}
