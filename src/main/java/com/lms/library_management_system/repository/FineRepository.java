package com.lms.library_management_system.repository;


import com.lms.library_management_system.entity.Fine;
import com.lms.library_management_system.enums.FineStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FineRepository extends JpaRepository<Fine, Long> {

    List<Fine> findByStatus(FineStatus status);

}