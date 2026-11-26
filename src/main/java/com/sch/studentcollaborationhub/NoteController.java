package com.sch.studentcollaborationhub;


import com.sch.studentcollaborationhub.service.DocumentTextService;
import com.sch.studentcollaborationhub.service.GeminiService;

import com.sch.studentcollaborationhub.model.Note;
import com.sch.studentcollaborationhub.service.NoteService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
public class NoteController {

    private final NoteService noteService;
    private final DocumentTextService documentTextService;
private final GeminiService geminiService;

    public NoteController(
        NoteService noteService,
        DocumentTextService documentTextService,
        GeminiService geminiService) {

    this.noteService = noteService;
    this.documentTextService = documentTextService;
    this.geminiService = geminiService;
}

@GetMapping("/notes")
public String notes(Model model) {

    model.addAttribute("notes", noteService.getAllNotes());

    return "notes";
}

   @GetMapping("/notes/download/{id}")
public ResponseEntity<Resource> downloadNote(@PathVariable Long id) throws IOException {

    Note note = noteService.getNoteById(id);

    if (note == null) {
        return ResponseEntity.notFound().build();
    }

    Path filePath = Paths.get(note.getFilePath());

    Resource resource = new UrlResource(filePath.toUri());

    if (!resource.exists()) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok()
            .header(
                    HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=\"" + note.getFileName() + "\""
            )
            .body(resource);
}

    @PostMapping("/notes/add")
    public String addNote(
            @ModelAttribute Note note,
            @RequestParam("file") MultipartFile file) throws IOException {

        if (!file.isEmpty()) {

            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String originalFileName = file.getOriginalFilename();

            String uniqueFileName =
                    UUID.randomUUID() + "_" + originalFileName;

            Path filePath = uploadPath.resolve(uniqueFileName);

            Files.copy(file.getInputStream(), filePath);

            note.setFileName(originalFileName);
            note.setFilePath(filePath.toString());
        }

        noteService.saveNote(note);

        return "redirect:/notes";
    }
    
    @GetMapping("/notes/summary/{id}")
    public String generateNoteSummary(
            @PathVariable Long id,
            Model model) {

        Note note = noteService.getNoteById(id);

        if (note == null) {
            return "redirect:/notes";
        }

         try {
    long start = System.currentTimeMillis();

    String text = documentTextService.extractText(
            note.getFilePath()
    );

    System.out.println("Text Extraction Time: "
            + (System.currentTimeMillis() - start) + " ms");

    long aiStart = System.currentTimeMillis();

    String summary = geminiService.generateSummary(text);

    System.out.println("Gemini API Time: "
            + (System.currentTimeMillis() - aiStart) + " ms");

    model.addAttribute("aiTitle", "AI Summary");
    model.addAttribute("aiResult", summary);
    model.addAttribute("aiNote", note);

} catch (Exception e) {

    e.printStackTrace();

    model.addAttribute(
            "aiError",
            "Summary generate nahi hui. Please check the document and try again."
    );

    model.addAttribute("aiNote", note);
}
        return "note-ai-result";
    }

    @GetMapping("/notes/questions/{id}")
    public String generateNoteQuestions(
            @PathVariable Long id,
            Model model) {

        Note note = noteService.getNoteById(id);

        if (note == null) {
            return "redirect:/notes";
        }

        try {
            String text = documentTextService.extractText(
                    note.getFilePath()
            );

            String questions = geminiService.generateQuestions(text);

            model.addAttribute("aiTitle", "AI Questions");
            model.addAttribute("aiResult", questions);
            model.addAttribute("aiNote", note);

        } catch (Exception e) {
            model.addAttribute(
                    "aiError",
                    "Questions generate nahi hue. Please check the document and try again."
            );
            model.addAttribute("aiNote", note);
        }

        return "note-ai-result";
    }

}