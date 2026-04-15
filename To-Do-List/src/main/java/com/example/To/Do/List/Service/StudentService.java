package com.example.To.Do.List.Service;

import com.example.To.Do.List.Models.Student;
import com.example.To.Do.List.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentrepo;

    public Student addstudent(Student student){
        return studentrepo.save(student);
    }
    public List<Student>getstudent(){
        return studentrepo.findAll();
    }
    public Student getstudentbyid(int id){
        return studentrepo.findById(id).orElse(null);
    }
    public Student updateStudent(int id,Student student){
        Student existing=studentrepo.findById(id).orElse(null);
        if(existing!=null){
            existing.setStudentName(student.getStudentName());
            existing.setEmail(student.getEmail());
            return studentrepo.save(existing);
        }
return null;
    }
    public String Deletestudent(int id){
        studentrepo.deleteById(id);
        return "student Deleted Successfully";
    }
}
