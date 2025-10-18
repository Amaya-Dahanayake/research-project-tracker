package lk.ijse.cmjd.researchtracker.service;

import lk.ijse.cmjd.researchtracker.dto.ProjectDTO;
import lk.ijse.cmjd.researchtracker.entity.Project;
import lk.ijse.cmjd.researchtracker.entity.User;
import lk.ijse.cmjd.researchtracker.repository.ProjectRepository;
import lk.ijse.cmjd.researchtracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    public Project createProject(ProjectDTO projectDTO) {
        Project project = new Project();
        project.setTitle(projectDTO.getTitle());
        project.setSummary(projectDTO.getSummary());
        project.setStatus(Project.ProjectStatus.valueOf(projectDTO.getStatus()));
        project.setTags(projectDTO.getTags());
        project.setStartDate(projectDTO.getStartDate());
        project.setEndDate(projectDTO.getEndDate());

        Optional<User> pi = userRepository.findById(projectDTO.getPiId());
        if (pi.isPresent()) {
            project.setPi(pi.get());
        }

        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(String id) {
        return projectRepository.findById(id);
    }

    public Project updateProject(String id, ProjectDTO projectDTO) {
        Optional<Project> existingProject = projectRepository.findById(id);
        if (existingProject.isPresent()) {
            Project project = existingProject.get();
            project.setTitle(projectDTO.getTitle());
            project.setSummary(projectDTO.getSummary());
            project.setTags(projectDTO.getTags());
            project.setStartDate(projectDTO.getStartDate());
            project.setEndDate(projectDTO.getEndDate());
            
            return projectRepository.save(project);
        }
        return null;
    }

    public void deleteProject(String id) {
        projectRepository.deleteById(id);
    }

    public Project updateProjectStatus(String id, String status) {
        Optional<Project> existingProject = projectRepository.findById(id);
        if (existingProject.isPresent()) {
            Project project = existingProject.get();
            project.setStatus(Project.ProjectStatus.valueOf(status));
            return projectRepository.save(project);
        }
        return null;
    }
}