package com.example.Students_Data.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Students_Data.StudentEntity.Students;

public interface StudentsRepository extends JpaRepository<Students, Integer>{

}
