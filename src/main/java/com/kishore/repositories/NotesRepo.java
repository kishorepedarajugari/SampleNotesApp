package com.kishore.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kishore.ntity.Notes;
import com.kishore.ntity.User;

public interface NotesRepo extends JpaRepository<Notes, Integer>{
    List<Notes> findByUser(User user);
}
