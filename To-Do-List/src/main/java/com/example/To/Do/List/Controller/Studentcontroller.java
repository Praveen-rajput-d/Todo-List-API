package com.example.To.Do.List.Controller;

import com.example.To.Do.List.Models.Student;
import com.example.To.Do.List.Service.StudentService;
import com.example.To.Do.List.Service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class Studentcontroller {
    @Autowired
    private StudentService studentService;
    @PostMapping
    public Student createstudent( @RequestBody  Student student){
        return studentService.addstudent(student);
    }
    @GetMapping
    public List<Student>getallstudent(){
        return studentService.getstudent();
    }
    @GetMapping("/{id}")
    public Student getstudentbyid(@PathVariable  int id){
        return studentService.getstudentbyid(id);

    }
    @DeleteMapping("/{id}")
    public void deletestudents( @PathVariable  int id){
        studentService.Deletestudent(id);
    }

    @PutMapping("/{id}")
    public Student updatestudnet(@PathVariable int id,@RequestBody Student student){
        return studentService.updateStudent(id,student);
    }
}
