package com.minio.minio.controller;

import java.io.InputStream;
import org.springframework.http.HttpHeaders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.minio.minio.service.FileService;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    FileService fileService; 

    /*
     * uploadFile : Cette méthode gère les requêtes HTTP POST pour télécharger un fichier.
     * Elle prend en paramètre un fichier (file) envoyé dans la requête.
     * Elle utilise le service FileService pour effectuer le téléchargement du fichier.
     * En cas de succès, elle renvoie une réponse HTTP avec un code d'état 200 et un message de succès.
     * En cas d'erreur, elle renvoie une réponse HTTP avec un code d'état 500 et un message d'erreur.
     */
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file){

        try {
            String response = fileService.UploadFile(file);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error during the file's uploading !" + e.getMessage());
        }

    }

    /*
     * downloadFile : Cette méthode gère les requêtes HTTP GET pour télécharger un fichier.
     * Elle prend en paramètre le nom du fichier à télécharger (fileName) depuis l'URL.
     * Elle utilise le service FileService pour obtenir un flux d'entrée (InputStream) du fichier.
     * Le contenu du fichier est lu en tant que tableau d'octets et renvoyé dans la réponse HTTP avec les en-têtes appropriés pour le téléchargement.
     * En cas d'erreur, elle renvoie une réponse HTTP avec un code d'état 500 et un corps vide. 
     */
    @GetMapping("/download/{fileName}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable String fileName){
        try {
            InputStream fileStream = fileService.DownloadFile(fileName);
            byte[] content = fileStream.readAllBytes();
            return ResponseEntity.ok()
                                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                                .body(content);
        } catch (Exception e) {
            System.out.println("Error during the file's downloading !" + e.getMessage());
            return ResponseEntity.status(500).body(null);
        }
    }
    
}
