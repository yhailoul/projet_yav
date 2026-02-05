package fr.eni.projetyav.bll;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.stream.Stream;

public class StorageManagerImpl implements StorageManager {

    private final Path rootLocation = Paths.get("uploads");

    @Override
    public Stream<Path> loadAll() {
        try {
            return Files.walk(this.rootLocation, 1)
                    .filter(path -> !path.equals(this.rootLocation))
                    .map(this.rootLocation::relativize);
        }catch(IOException e){
            throw new RuntimeException("Impossible de lister les fichiers!", e);
        }
    }

    @Override
    public void store(MultipartFile file) {
        try{
            if (file.isEmpty()){
                throw new RuntimeException("Fichier vide");
            }
            Files.copy(file.getInputStream(), rootLocation.resolve(file.getOriginalFilename()),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e){
            throw new RuntimeException("Impossible de stocker le fichier", e);
        }


    }

    @Override
    public Path load(String filename) {
        return rootLocation.resolve(filename);
    }

    @Override
    public Resource loadAsResource(String filename) {
        try{
            Path file = load(filename);
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists() || resource.isReadable()){
                return resource;
            } else {
    throw new RuntimeException("le fichier n'est pas lisible :" + filename);
            }
        }catch (MalformedURLException e){
            throw new RuntimeException("Fichier introuvable: " + filename, e);
        }
    }

    @Override
    public void deleteAll() {

    }

    @Override
    public void init() {
        try{
            Files.createDirectories(rootLocation);
        } catch (IOException e){
            throw new RuntimeException("Impossible d'initialiser le stockage!", e);
        }

    }
}
