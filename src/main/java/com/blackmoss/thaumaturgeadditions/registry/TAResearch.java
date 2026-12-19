package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.research.ResearchCategories;

import java.io.IOException;
import java.net.JarURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Enumeration;
import java.util.Set;
import java.util.TreeSet;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public final class TAResearch {
    private static final String CATEGORY = "THAUMATURGEADDITIONS";
    private static final String RESOURCE_ROOT = "assets/thaumaturgeadditions";
    private static final String RESEARCH_DIR = "research/";

    public static void register() {
        if (!ResearchCategories.researchCategories.containsKey(CATEGORY)) {
            ResearchCategories.registerCategory(
                    CATEGORY,
                    "FIRSTSTEPS",
                    new AspectList()
                            .add(Aspect.AIR, 1)
                            .add(Aspect.EARTH, 1)
                            .add(Aspect.FIRE, 1)
                            .add(Aspect.WATER, 1)
                            .add(Aspect.ORDER, 1)
                            .add(Aspect.ENTROPY, 1),
                    ThaumaturgeAdditions.rl("textures/research/cat_thaumaturgeadditions.png"),
                    new ResourceLocation("thaumcraft", "textures/blocks/metal_alchemical.png"));
        }
        for (String file : findResearchFiles()) {
            ThaumcraftApi.registerResearchLocation(ThaumaturgeAdditions.rl(RESEARCH_DIR + file));
        }
    }

    private static Set<String> findResearchFiles() {
        Set<String> files = new TreeSet<>();
        try {
            Enumeration<URL> roots = TAResearch.class.getClassLoader().getResources(RESOURCE_ROOT);
            while (roots.hasMoreElements()) {
                collectResearchFiles(roots.nextElement(), files);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to scan research resources", e);
        }
        return files;
    }

    private static void collectResearchFiles(URL rootUrl, Set<String> files) throws IOException {
        String protocol = rootUrl.getProtocol();
        if ("file".equals(protocol)) {
            try {
                Path researchDir = Paths.get(rootUrl.toURI()).resolve(RESEARCH_DIR);
                if (Files.isDirectory(researchDir)) {
                    try (DirectoryStream<Path> stream = Files.newDirectoryStream(researchDir, "*.json")) {
                        for (Path file : stream) {
                            if (Files.isRegularFile(file)) {
                                files.add(file.getFileName().toString());
                            }
                        }
                    }
                }
            } catch (URISyntaxException e) {
                throw new IOException("Invalid research resource URL: " + rootUrl, e);
            }
        } else if ("jar".equals(protocol)) {
            JarURLConnection connection = (JarURLConnection) rootUrl.openConnection();
            connection.setUseCaches(false);
            try (JarFile jar = connection.getJarFile()) {
                collectFromJar(jar, files);
            }
        }
    }

    private static void collectFromJar(JarFile jar, Set<String> files) {
        String prefix = RESOURCE_ROOT + "/" + RESEARCH_DIR;
        Enumeration<JarEntry> entries = jar.entries();
        while (entries.hasMoreElements()) {
            String name = entries.nextElement().getName();
            if (name.startsWith(prefix) && name.endsWith(".json")) {
                String file = name.substring(prefix.length());
                if (!file.isEmpty() && file.indexOf('/') < 0) {
                    files.add(file);
                }
            }
        }
    }
}
