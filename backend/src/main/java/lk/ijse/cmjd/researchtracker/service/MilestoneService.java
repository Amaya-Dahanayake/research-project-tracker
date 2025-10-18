package lk.ijse.cmjd.researchtracker.service;

import lk.ijse.cmjd.researchtracker.dto.MilestoneDTO;
import lk.ijse.cmjd.researchtracker.entity.Milestone;
import lk.ijse.cmjd.researchtracker.entity.Project;
import lk.ijse.cmjd.researchtracker.entity.User;
import lk.ijse.cmjd.researchtracker.repository.MilestoneRepository;
import lk.ijse.cmjd.researchtracker.repository.ProjectRepository;
import lk.ijse.cmjd.researchtracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MilestoneService {

    @Autowired
    private MilestoneRepository milestoneRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    public Milestone createMilestone(MilestoneDTO milestoneDTO) {
        Milestone milestone = new Milestone();
        milestone.setTitle(milestoneDTO.getTitle());
        milestone.setDescription(milestoneDTO.getDescription());
        milestone.setDueDate(milestoneDTO.getDueDate());
        milestone.setIsCompleted(milestoneDTO.getIsCompleted());

        Optional<Project> project = projectRepository.findById(milestoneDTO.getProjectId());
        if (project.isPresent()) {
            milestone.setProject(project.get());
        }

        Optional<User> createdBy = userRepository.findById(milestoneDTO.getCreatedById());
        if (createdBy.isPresent()) {
            milestone.setCreatedBy(createdBy.get());
        }

        return milestoneRepository.save(milestone);
    }

    public List<Milestone> getMilestonesByProject(String projectId) {
        return milestoneRepository.findByProjectId(projectId);
    }

    public Milestone updateMilestone(String id, MilestoneDTO milestoneDTO) {
        Optional<Milestone> existingMilestone = milestoneRepository.findById(id);
        if (existingMilestone.isPresent()) {
            Milestone milestone = existingMilestone.get();
            milestone.setTitle(milestoneDTO.getTitle());
            milestone.setDescription(milestoneDTO.getDescription());
            milestone.setDueDate(milestoneDTO.getDueDate());
            milestone.setIsCompleted(milestoneDTO.getIsCompleted());
            
            return milestoneRepository.save(milestone);
        }
        return null;
    }

    public void deleteMilestone(String id) {
        milestoneRepository.deleteById(id);
    }
}