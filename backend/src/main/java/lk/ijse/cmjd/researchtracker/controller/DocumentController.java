package lk.ijse.cmjd.researchtracker.controller;

import lk.ijse.cmjd.researchtracker.dto.DocumentDTO;
import lk.ijse.cmjd.researchtracker.entity.Document;
import lk.ijse.cmjd.researchtracker.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @GetMapping("/projects/{id}/documents")
    public ResponseEntity<List<Document>> getDocumentsByProject(@PathVariable("id") String projectId) {
        List<Document> documents = documentService.getDocumentsByProject(projectId);
        return ResponseEntity.ok(documents);
    }

    @PostMapping("/projects/{id}/documents")
    public ResponseEntity<Document> createDocument(@PathVariable("id") String projectId, @RequestBody DocumentDTO documentDTO) {
        documentDTO.setProjectId(projectId);
        Document document = documentService.createDocument(documentDTO);
        return ResponseEntity.ok(document);
    }

    @DeleteMapping("/documents/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable String id) {
        documentService.deleteDocument(id);
        return ResponseEntity.ok().build();
    }
}