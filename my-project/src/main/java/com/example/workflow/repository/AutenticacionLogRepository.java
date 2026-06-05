package com.example.workflow.repository;

import com.example.workflow.model.AutenticacionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutenticacionLogRepository extends JpaRepository<AutenticacionLog, Long> {
}