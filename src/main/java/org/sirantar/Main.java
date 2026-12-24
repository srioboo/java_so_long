package org.sirantar;

import org.sirantar.logic.GameSession;
import org.sirantar.maps.GameMap;
import org.sirantar.maps.MapLoader;
import org.sirantar.utils.Utils;

import java.io.IOException;
import java.nio.file.Path;

/** Entry point. Uses the instance main method of Java 25 (JEP 512): run it with Java 25 or later. */
public class Main {
    void main(String[] args) {
        if (args.length != 1) {
            Utils.error("To launch: java -jar j_so_long.jar path/to/map.ber");
            return;
        }
        try {
            GameMap map = new MapLoader().getMap(Path.of(args[0]));
            GameSession.launch(map);
        } catch (IOException | IllegalArgumentException exception) {
            Utils.error(exception.getMessage());
        }
    }
}
