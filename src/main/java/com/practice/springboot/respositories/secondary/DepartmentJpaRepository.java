package com.practice.springboot.respositories.secondary;

import com.practice.springboot.dao_entities.secondary.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentJpaRepository extends JpaRepository<Department,Long> {

}
