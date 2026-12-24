package org.sirantar.logic;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/** Texture/image loading and cleanup corresponding to so_manage_images.c. */
public final class AssetManager implements AutoCloseable {
    public static final String WALL = "./textures/wall_64.png";
    public static final String OCEAN = "./textures/ocean_64.png";
    public static final String EXIT = "./textures/wooden_door_64.png";
    public static final String FISH = "./textures/clown-fish_64.png";
    public static final String PLAYER = "./textures/dolphin_64.png";

    private final Map<String, BufferedImage> images = new HashMap<>();

    /**
     * Loads a texture bundled in the jar (src/main/resources). The path keeps the C form
     * "./textures/x.png" and is resolved against the classpath root.
     */
    public BufferedImage getTexture(String relativePath) throws IOException {
        String resource = "/" + relativePath.replaceFirst("^\\./", "");
        try (InputStream in = AssetManager.class.getResourceAsStream(resource)) {
            if (in == null) throw new IOException("Can't load the texture: " + relativePath);
            BufferedImage image = ImageIO.read(in);
            if (image == null) throw new IOException("Can't load the texture: " + relativePath);
            return image;
        }
    }

    public BufferedImage getImage(String relativePath) throws IOException {
        BufferedImage cached = images.get(relativePath);
        if (cached != null) return cached;
        BufferedImage loaded = getTexture(relativePath);
        images.put(relativePath, loaded);
        return loaded;
    }

    public AssetManager getObjectsImages() throws IOException {
        getImage(WALL);
        getImage(OCEAN);
        getImage(EXIT);
        getImage(FISH);
        getImage(PLAYER);
        return this;
    }

    public void deleteImages() { images.clear(); }
    @Override public void close() { deleteImages(); }
}
