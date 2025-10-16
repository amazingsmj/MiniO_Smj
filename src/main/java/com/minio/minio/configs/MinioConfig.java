package com.minio.minio.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.minio.MinioClient;

@Configuration
public class MinioConfig {
    
    @Value("${minio.server.url}") // Récupère l'URL du serveur MinIO depuis le fichier de configuration application.properties
    private String minioUrl;

    @Value("${minio.server.access-key}") // Récupère la clé d'accès depuis le fichier de configuration application.properties
    private String accessKey;

    @Value("${minio.server.secret-key}") // Récupère la clé secrète depuis le fichier de configuration application.properties
    private String secretKey;

    /*
     * minioClient sera utilisé pour interagir avec le serveur MinIO
     * Il est configuré avec l'URL du serveur MinIO et les informations d'identification
     * (accessKey et secretKey) pour l'authentification.
     * Le bean MinioClient est créé et géré par le conteneur Spring,
     * ce qui permet de l'injecter facilement dans d'autres composants de l'application.    
     */
    @Bean
    public MinioClient minioClient(){
        return MinioClient.builder()
                           .endpoint(minioUrl)
                           .credentials(accessKey, secretKey)
                           .build();
    }

}
