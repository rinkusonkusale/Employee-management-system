package com.empmang.Empmanaement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empmang.Empmanaement.Entity.Employee;

public interface EmpRepository extends JpaRepository<Employee,Long> {

}
