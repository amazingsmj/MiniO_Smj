package com.minio.minio.service;

import java.io.InputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import io.minio.BucketExistsArgs;
import io.minio.GetObjectArgs;
import io.minio.GetObjectResponse;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.ObjectWriteResponse;
import io.minio.PutObjectArgs;

@Service
public class FileService {
    
    @Autowired // Injection du bean MinioClient défini dans MinioConfig
    private MinioClient minioClient;

    @Value("${minio.server.bucket-name}") // Récupère le nom du bucket depuis le fichier de configuration application.properties
    private String bucketName;

    /*
     * UploadFile : Cette méthode prend en entrée un fichier MultipartFile (représentant le fichier à télécharger) et retourne une chaîne de caractères.
     * Elle peut lancer une exception en cas d'erreur lors du téléchargement.
     */
    public String UploadFile(MultipartFile file) throws Exception{
        String fileName = file.getOriginalFilename(); // Récupère le nom original du fichier téléchargé, utilise le client MinIO pour télécharger le fichier dans le bucket spécifié 
        
        InputStream fileInputStream = file.getInputStream(); // Obtient le flux d'entrée du fichier téléchargé

        if(!minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build())){ // Vérifie si le bucket spécifié existe déjà sur le serveur MinIO
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build()); // Si le bucket n'existe pas, il est créé en utilisant le nom spécifié
        }

        /*
         * PutObjectArgs : Cette classe est utilisée pour construire les arguments nécessaires à l'opération de mise en objet (téléchargement de fichier) dans MinIO.
         * Elle utilise le pattern de conception Builder pour faciliter la création des instances avec les paramètres requis.
         * Les arguments spécifiés incluent le nom du bucket, le nom de l'objet (fichier), le flux d'entrée du fichier, sa taille et son type de contenu.
         * Enfin, l'objet PutObjectArgs est construit en appelant la méthode build() du builder.
         */
        PutObjectArgs putObjectArgs = PutObjectArgs.builder()
                                                   .bucket(bucketName) // Spécifie le nom du bucket où le fichier sera stocké
                                                   .object(fileName) // Spécifie le nom de l'objet (fichier)
                                                   .stream(fileInputStream, file.getSize(), -1) // Spécifie le flux d'entrée du fichier, sa taille et un paramètre optionnel pour la taille de chaque partie (ici -1 signifie que MinIO gérera automatiquement la taille des parties)
                                                   .contentType(file.getContentType()) // Spécifie le type de contenu du fichier
                                                   .build(); // Construit les arguments pour l'opération de mise en objet

        ObjectWriteResponse response = minioClient.putObject(putObjectArgs); // Effectue l'opération de mise en objet en utilisant les arguments spécifiés

        return response.toString(); // Retourne la réponse de l'opération de mise en objet sous forme de chaîne

    }

    /*
     * DownloadFile : Cette méthode prend en entrée le nom d'un fichier (fileName)
     *                                 et retourne un flux d'entrée (InputStream) 
     *                                 représentant le contenu du fichier téléchargé.
     * Elle peut lancer une exception en cas d'erreur lors du téléchargement.
     */
    public InputStream DownloadFile(String fileName) throws Exception{
        return minioClient.getObject(
        GetObjectArgs.builder()
            .bucket(bucketName)
            .object(fileName)
            .build()
        );
    }

}
