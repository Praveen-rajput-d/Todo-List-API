package com.example.To.Do.List.Service;

import com.example.To.Do.List.Models.Employee;
import com.example.To.Do.List.Models.Student;
import com.example.To.Do.List.Repository.EmployeeRepository;
import com.example.To.Do.List.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository  EmployeeRepository;//object created by autowired

    //save Emplyee
    public Employee addEmployee(Employee employee){
        return EmployeeRepository.save(employee);
    }
    //get Employee
    public List<Employee>getallEmplyee(){
        return EmployeeRepository.findAll();
    }

    //get by id
    public Employee getEmployeeid(int id){
        return EmployeeRepository.findById(id).orElse(null);
    }

    //delete
    public void DeleteEmployee(int id){
        EmployeeRepository.deleteById(id);
    }
    //update
    public Employee updateEmployee(int id,Employee employee){
        Employee existing= EmployeeRepository.findById(id).orElse(null);
        if(existing!=null){
            existing.setEmpDepart(employee.getEmpDepart());
            existing.setEmpEmail(employee.getEmpEmail());
            existing.setEmpName(employee.getEmpName());
            existing.setSalary(employee.getSalary());
            EmployeeRepository.save(existing);
        }
        return null;
    }



}
