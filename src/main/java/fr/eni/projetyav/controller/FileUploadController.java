//package fr.eni.projetyav.controller;
//
//import fr.eni.projetyav.bll.StorageManager;
//import fr.eni.projetyav.uploadingfiles.storage.StorageFileNotFoundException;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.Resource;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//
//import java.util.stream.Collectors;
//
//@Controller
//public class FileUploadController {
//
//    private final StorageManager storageManager;
//
//    @Autowired
//    public FileUploadController(StorageManager storageManager)
//    {
//        this.storageManager = storageManager;
//    }
//
//    @GetMapping("/upload")
//    public String listUploadedFiles(Model model) {
//
//        model.addAttribute("files", storageManager.loadAll().map(
//                        path ->
//                                MvcUriComponentsBuilder.fromMethodName(FileUploadController.class,
//                                        "serveFile",
//                                        path.getFileName().toString()).build().toUri().toString())
//                .collect(Collectors.toList()));
//        return "uploadForm";
//    }
//
//    @GetMapping("/file/{filename:.+}")
//    @ResponseBody
//    public ResponseEntity<Resource> serveFile(@PathVariable String filename){
//
//        Resource file = (Resource) storageManager.loadAsResource(filename);
//
//        if(file == null)
//            return  ResponseEntity.notFound().build();
//
//        return  ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
//                "attachment; filename=\""+ file.getFilename() + "\"").body(file);
//    }
//
//    @PostMapping("/upload")
//    public String handleFileUpload (@RequestParam("file")MultipartFile file,
//                                    RedirectAttributes redirectAttributes){
//        storageManager.store(file);
//        redirectAttributes.addFlashAttribute("message",
//                "Votre fichier a été téléchargé avec succès" + file.getOriginalFilename() + "!");
//
//        return "redirect:/";
//    }
//    @GetMapping("/images/{filename}")
//    public Resource getImage (@PathVariable String filename){
//        Resource resource = storageManager.loadAsResource(filename);
//        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(resource).getBody();
//    }
//
//    @ExceptionHandler(StorageFileNotFoundException.class)
//    public ResponseEntity<?>
//    handleStorageFileNotFound(StorageFileNotFoundException exc) {
//        return ResponseEntity.notFound().build();
//    }
//}
