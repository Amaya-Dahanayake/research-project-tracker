package lk.ijse.cmjd.researchtracker.repository;

import lk.ijse.cmjd.researchtracker.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, String> {
    List<Project> findByPiId(String piId);
}