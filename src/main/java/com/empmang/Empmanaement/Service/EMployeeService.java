package com.empmang.Empmanaement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.empmang.Empmanaement.Entity.Employee;
import com.empmang.Empmanaement.repository.EmpRepository;

@Service
public class EMployeeService {
	@Autowired 
	private EmpRepository repository;
	
	public List<Employee> getAll()
	{
		return repository.findAll();
	}
	public void save(Employee emp)
	{
		repository.save(emp);
	}
	public Employee  getByID(Long id)
	{
		return repository.findById(id).orElse(null);
	}
	public void delete(Long id)
	{
		repository.deleteById(id);
	}

}
