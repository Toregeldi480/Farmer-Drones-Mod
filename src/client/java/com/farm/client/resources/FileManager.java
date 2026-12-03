package com.farm.client.resources;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.FileUtil;
import org.jspecify.annotations.NullMarked;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

public class FileManager implements ResourceManager {
    private static Path rootDir;
    private Path currentFile;

    public FileManager(final Minecraft minecraft) {
        rootDir = Path.of(minecraft.gameDirectory.getAbsolutePath() + "/" + "farmer-drones/files/");
        currentFile = rootDir;
        try {
            FileUtil.createDirectoriesSafe(rootDir);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void createPath(String name) throws IOException {
        Path path = Path.of(rootDir.toString() + "/" + name);
        if (currentFile != null) {
            if (Files.isDirectory(currentFile)) {
                path = Path.of(currentFile.toString() + "/" + name);
            } else {
                path = Path.of(currentFile.getParent() + "/" + name);
            }
        }
        if (name.endsWith("/")) {
            Files.createDirectory(path);
        } else {
            Files.createFile(path);
        }
    }

    public void deleteCurrentPath() {
        try {
            if (isRootPath(currentFile)) return;
            Path parent = currentFile.getParent();
            Files.deleteIfExists(currentFile);
            setSelected(parent);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isRootPath(Path path) {
        try {
            return Files.isSameFile(path, rootDir);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Path> extractFiles() {
        try {
            return Files.list(rootDir).toList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Path> extractFiles(Path path) {
        try {
            return Files.list(path).toList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Path getSelected() {
        return this.currentFile;
    }

    public void setSelected(final Path path) {
        this.currentFile = path;
    }

    @Override
    @NullMarked
    public Set<String> getNamespaces() {
        return Set.of();
    }

    @Override
    @NullMarked
    public List<Resource> getResourceStack(Identifier location) {
        return List.of();
    }

    @Override
    @NullMarked
    public Map<Identifier, Resource> listResources(String directory, Selector selector) {
        return Map.of();
    }

    @Override
    @NullMarked
    public Map<Identifier, List<Resource>> listResourceStacks(String directory, Selector selector) {
        return Map.of();
    }

    @Override
    @NullMarked
    public Stream<PackResources> listPacks() {
        return Stream.empty();
    }

    @Override
    @NullMarked
    public Optional<Resource> getResource(Identifier location) {
        return Optional.empty();
    }
}
