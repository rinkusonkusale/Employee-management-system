package com.empmang.Empmanaement.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.empmang.Empmanaement.Entity.Leavemanage;

public interface LeaveRepository extends JpaRepository<Leavemanage,Long> {

}
