package com.example.FullStack.contoller;

import com.example.FullStack.model.Experience;
import com.example.FullStack.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/experiences")
@CrossOrigin("*")
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;
    @PostMapping("/addExperience/{empId}")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public Experience addExperience(@PathVariable Long empId, @RequestBody Experience experience) {
        return experienceService.addExperience(empId, experience);
    }

    @GetMapping("/getAllExperiences")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public List<Experience> getAllExperiences() {
        return experienceService.getAllExperiences();
    }

    @GetMapping("/getExperienceById/{expId}")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public Experience getExperienceById(@PathVariable Long expId) {
        return experienceService.getExperienceById(expId);
    }

    @PutMapping("/updateExperience/{expId}")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public Experience updateExperience(@PathVariable Long expId, @RequestBody Experience experience) {
        return experienceService.updateExperience(expId, experience);
    }

    @DeleteMapping("/deleteExperience/{expId}")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public String deleteExperience(@PathVariable Long expId) {
        experienceService.deleteExperience(expId);
        return "Experience deleted successfully!";
    }
}
