package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Entity.Academics;
public interface AcademicRepository extends JpaRepository<Academics, Long> {

}
