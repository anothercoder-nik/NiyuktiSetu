package com.example.niyuktisetu.repository;

import com.example.niyuktisetu.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    Optional<Candidate> findByRfidAndRollNumber(String rfid, String rollNumber);
}
