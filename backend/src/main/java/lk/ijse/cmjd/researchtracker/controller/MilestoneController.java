package lk.ijse.cmjd.researchtracker.controller;

import lk.ijse.cmjd.researchtracker.dto.MilestoneDTO;
import lk.ijse.cmjd.researchtracker.entity.Milestone;
import lk.ijse.cmjd.researchtracker.service.MilestoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class MilestoneController {

    @Autowired
    private MilestoneService milestoneService;

    @GetMapping("/projects/{id}/milestones")
    public ResponseEntity<List<Milestone>> getMilestonesByProject(@PathVariable("id") String projectId) {
        List<Milestone> milestones = milestoneService.getMilestonesByProject(projectId);
        return ResponseEntity.ok(milestones);
    }

    @PostMapping("/projects/{id}/milestones")
    public ResponseEntity<Milestone> createMilestone(@PathVariable("id") String projectId, @RequestBody MilestoneDTO milestoneDTO) {
        milestoneDTO.setProjectId(projectId);
        Milestone milestone = milestoneService.createMilestone(milestoneDTO);
        return ResponseEntity.ok(milestone);
    }

    @PutMapping("/milestones/{id}")
    public ResponseEntity<Milestone> updateMilestone(@PathVariable String id, @RequestBody MilestoneDTO milestoneDTO) {
        Milestone milestone = milestoneService.updateMilestone(id, milestoneDTO);
        if (milestone != null) {
            return ResponseEntity.ok(milestone);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/milestones/{id}")
    public ResponseEntity<Void> deleteMilestone(@PathVariable String id) {
        milestoneService.deleteMilestone(id);
        return ResponseEntity.ok().build();
    }
}