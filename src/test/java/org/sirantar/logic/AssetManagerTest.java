package org.sirantar.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.awt.image.BufferedImage;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AssetManagerTest {
    @ParameterizedTest
    @ValueSource(strings = {AssetManager.WALL, AssetManager.OCEAN, AssetManager.EXIT,
            AssetManager.FISH, AssetManager.PLAYER})
    void loadsEveryTextureFromTheClasspath(String texture) throws IOException {
        BufferedImage image = new AssetManager().getTexture(texture);
        assertEquals(64, image.getWidth());
        assertEquals(64, image.getHeight());
    }

    @Test
    void cachesImages() throws IOException {
        AssetManager assets = new AssetManager().getObjectsImages();
        assertSame(assets.getImage(AssetManager.WALL), assets.getImage(AssetManager.WALL));
    }

    @Test
    void failsOnMissingTexture() {
        var error = assertThrows(IOException.class, () -> new AssetManager().getTexture("./textures/none.png"));
        assertEquals("Can't load the texture: ./textures/none.png", error.getMessage());
    }
}
