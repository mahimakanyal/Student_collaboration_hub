package com.sch.studentcollaborationhub.repository;

import com.sch.studentcollaborationhub.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}