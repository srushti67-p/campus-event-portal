package com.campus.eventportal.repository;

import com.campus.eventportal.model.Registration;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    boolean existsByUserIdAndEventId(Long userId, Long eventId);
    long countByEventId(Long eventId);
    List<Registration> findByUserEmail(String email);
    List<Registration> findByEventId(Long eventId);
    void deleteByEventId(Long eventId);
    void deleteByUserEmailAndEventId(String email, Long eventId);
}
