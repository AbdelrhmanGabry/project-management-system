package com.example.pms.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.pms.model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task , UUID> {

}
