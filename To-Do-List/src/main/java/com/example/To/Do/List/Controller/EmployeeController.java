package com.example.To.Do.List.Controller;

import com.example.To.Do.List.Models.Employee;
import com.example.To.Do.List.Models.Student;
import com.example.To.Do.List.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeService.addEmployee(employee);
    }
    @GetMapping
    public List<Employee>getAllEmployee(){
        return employeeService.getallEmplyee();
    }
    @GetMapping("/{id}")
    public Employee getEmployeebyid( @PathVariable  int id){
        return employeeService.getEmployeeid(id);
    }

    @DeleteMapping("/{id}")
    public String DeleteEmployee(@PathVariable int id){
        employeeService.DeleteEmployee(id);
        return "Deleted successfully";
    }
    @PutMapping("/{id}")
    public Employee updatedEmployee(@PathVariable int id,@RequestBody Employee employee){
        return employeeService.updateEmployee(id,employee);
    }

}
