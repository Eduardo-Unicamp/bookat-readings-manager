package com.bookat.readings_manager.repository;

import com.bookat.readings_manager.entity.Reading;
import com.bookat.readings_manager.enums.ReadingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReadingRepository extends JpaRepository<Reading, UUID> {
    List<Reading> findByUserUserId(UUID userId);
    List<Reading> findByUserUserIdAndReadingStatus(UUID userId, ReadingStatus status);

}
