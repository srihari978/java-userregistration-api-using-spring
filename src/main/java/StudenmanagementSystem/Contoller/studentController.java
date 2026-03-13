package StudenmanagementSystem.Contoller;

import StudenmanagementSystem.Entity.Student;
import org.springframework.web.bind.annotation.*;
import StudenmanagementSystem.Service.serviceStudent;

@RestController
@RequestMapping("/api")
public class studentController {
    private final serviceStudent servicestudent;

    public studentController(serviceStudent servicestudent) {
        this.servicestudent = servicestudent;
    }
    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student){
        return servicestudent.addstudent(student);
    }
    @GetMapping("/addStudent/{id}")
    public Student getStudent(@PathVariable Long id){
       return servicestudent.getId(id);
    }
    @DeleteMapping("/StudentByID/{id}")
    public String deleted(@PathVariable Long id){
        servicestudent.deleteID(id);
        return "Student is deleted by "+id;
    }
}
