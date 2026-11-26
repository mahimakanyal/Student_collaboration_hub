package com.sch.studentcollaborationhub.repository;

import com.sch.studentcollaborationhub.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {

}