package com.hawana.springmvcproject;

import org.springframework.data.jpa.repository.JpaRepository;

public interface projectRepository extends JpaRepository<Student, Long> {
}
