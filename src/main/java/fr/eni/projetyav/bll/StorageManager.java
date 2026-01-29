package fr.eni.projetyav.bll;

import aj.org.objectweb.asm.commons.Remapper;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.stream.Stream;

public interface StorageManager {
    Stream<Path> loadAll();

    void store(MultipartFile file);

    Path load(String filename);

    Resource loadAsResource(String filename);

    void deleteAll();

    void init();
}
