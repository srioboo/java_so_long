package org.sirantar.logic;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/** Texture/image loading and cleanup corresponding to so_manage_images.c. */
public final class AssetManager implements AutoCloseable {
    private final Map<String, BufferedImage> images = new HashMap<>();

    public BufferedImage getTexture(String relativePath) throws IOException {
        Path path = Path.of(relativePath);
        if (!Files.isRegularFile(path)) return null;
        return ImageIO.read(path.toFile());
    }

    public BufferedImage getImage(String relativePath) throws IOException {
        BufferedImage cached = images.get(relativePath);
        if (cached != null) return cached;
        BufferedImage loaded = getTexture(relativePath);
        if (loaded != null) images.put(relativePath, loaded);
        return loaded;
    }

    public AssetManager getObjectsImages() throws IOException {
        getImage("./textures/wall_64.png");
        getImage("./textures/ocean_64.png");
        getImage("./textures/luffys_flag_64.png");
        getImage("./textures/clown-fish_64.png");
        getImage("./textures/dolphin_64.png");
        return this;
    }

    public void deleteImages() { images.clear(); }
    @Override public void close() { deleteImages(); }
}
