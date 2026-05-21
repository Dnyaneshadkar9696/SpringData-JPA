package com.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jpa.entity.StudentEntity;

@Repository
public interface  StudentDao extends JpaRepository<StudentEntity, Integer> {

}
