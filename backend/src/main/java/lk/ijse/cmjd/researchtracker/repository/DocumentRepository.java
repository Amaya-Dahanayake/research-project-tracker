package lk.ijse.cmjd.researchtracker.repository;

import lk.ijse.cmjd.researchtracker.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, String> {
    List<Document> findByProjectId(String projectId);
}