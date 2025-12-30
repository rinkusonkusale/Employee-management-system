package com.empmang.Empmanaement.Controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.empmang.Empmanaement.Entity.Document;
import com.empmang.Empmanaement.Service.DocumentService;


@Controller
public class DocumentController {
	
	@Autowired 
	
	private DocumentService documentService;

    @GetMapping("/upload")
    public String uploadPage(Model model) {
       model.addAttribute("documents", documentService.getAllDocuments());
    	
        return "upload";
    }
    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) throws IOException {
        documentService.saveFile(file);
        model.addAttribute("documents", documentService.getAllDocuments());
        model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
        return "upload";
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long id) {
        Document doc = documentService.getDocumentById(id).orElseThrow();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + doc.getFileName())
                .body(doc.getData());
    }
    @GetMapping("/delete/{id}")
    public String deleteFile(@PathVariable Long id, Model model) {
        documentService.deleteDocument(id);
        model.addAttribute("documents", documentService.getAllDocuments());
        model.addAttribute("message", "File deleted successfully");
        return "upload";
    }

}
