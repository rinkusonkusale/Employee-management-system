package com.empmang.Empmanaement.Service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.empmang.Empmanaement.Entity.Document;
import com.empmang.Empmanaement.repository.DocumentRepository;


@Service
public class DocumentService {
	  private final DocumentRepository documentRepository;
	    public DocumentService(DocumentRepository documentRepository) {
	        this.documentRepository = documentRepository;
	    }
	    public Document saveFile(MultipartFile file) throws IOException {
	        Document doc = new Document();
	        doc.setFileName(file.getOriginalFilename());
	        doc.setFileType(file.getContentType());
	        doc.setData(file.getBytes());
	        return documentRepository.save(doc);
	    }
	    public List<Document> getAllDocuments() {
	        return documentRepository.findAll();
	    }
	    public Optional<Document> getDocumentById(Long id) {
	        return documentRepository.findById(id);
	    }
	    public void deleteDocument(Long id) {
	        documentRepository.deleteById(id);
	    }
}
