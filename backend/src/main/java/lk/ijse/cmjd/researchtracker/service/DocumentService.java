package lk.ijse.cmjd.researchtracker.service;

import lk.ijse.cmjd.researchtracker.dto.DocumentDTO;
import lk.ijse.cmjd.researchtracker.entity.Document;
import lk.ijse.cmjd.researchtracker.entity.Project;
import lk.ijse.cmjd.researchtracker.entity.User;
import lk.ijse.cmjd.researchtracker.repository.DocumentRepository;
import lk.ijse.cmjd.researchtracker.repository.ProjectRepository;
import lk.ijse.cmjd.researchtracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    public Document createDocument(DocumentDTO documentDTO) {
        Document document = new Document();
        document.setTitle(documentDTO.getTitle());
        document.setDescription(documentDTO.getDescription());
        document.setUrlOrPath(documentDTO.getUrlOrPath());

        Optional<Project> project = projectRepository.findById(documentDTO.getProjectId());
        if (project.isPresent()) {
            document.setProject(project.get());
        }

        Optional<User> uploadedBy = userRepository.findById(documentDTO.getUploadedById());
        if (uploadedBy.isPresent()) {
            document.setUploadedBy(uploadedBy.get());
        }

        return documentRepository.save(document);
    }

    public List<Document> getDocumentsByProject(String projectId) {
        return documentRepository.findByProjectId(projectId);
    }

    public void deleteDocument(String id) {
        documentRepository.deleteById(id);
    }
}