package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Notes;
import com.example.demo.entities.User;


public interface NotesRepository extends JpaRepository<Notes, Long> {
		List<Notes> findByUser_Id(Long userId);
}
