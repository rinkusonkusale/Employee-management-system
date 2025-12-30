package com.empmang.Empmanaement.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.empmang.Empmanaement.Entity.Leavemanage;
import com.empmang.Empmanaement.repository.LeaveRepository;

import java.util.List;

@Service
public class LeaveService {
	
	@Autowired
	private  LeaveRepository repo;
	
	public List<Leavemanage> getAll()
	{
		return repo.findAll();
	}
	public void save(Leavemanage leave) {
		repo.save(leave);
	}
	public Leavemanage  getByID(Long id)
	{
		return repo.findById(id).orElse(null);
	}
	public void delete(Long id) {
		repo.deleteById(id);
	}
}






