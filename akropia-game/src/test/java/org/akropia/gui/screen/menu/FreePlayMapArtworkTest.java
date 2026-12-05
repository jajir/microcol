package org.akropia.gui.screen.menu;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.xml.parsers.DocumentBuilderFactory;
import org.akropia.model.Difficulty;
import org.akropia.model.EuropeanNation;
import org.akropia.model.Location;
import org.akropia.model.TerrainType;
import org.akropia.model.game.FreePlayMap;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.generation.NorthAmericaWorld;
import org.akropia.model.store.WorldMapPo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class FreePlayMapArtworkTest {
    @ParameterizedTest
    @EnumSource(FreePlayMap.class)
    void vectorPreviewMatchesBundledTerrain(final FreePlayMap world)
            throws Exception {
        final WorldMapPo map = world == FreePlayMap.NORTH_AMERICA
                ? NorthAmericaWorld
                        .create(EuropeanNation.DUTCH, Difficulty.CONQUISTADOR)
                        .getMap()
                : new GameModelPoDao().loadFromClassPath(world.getResource())
                        .getModel().getMap();
        final String file = world.name().toLowerCase(Locale.ROOT).replace('_',
                '-');
        final DocumentBuilderFactory factory = DocumentBuilderFactory
                .newInstance();
        factory.setFeature(
                "http://apache.org/xml/features/disallow-doctype-decl", true);
        final org.w3c.dom.Element svg = factory
                .newDocumentBuilder().parse(Path
                        .of("src/graphics/free-play", file + ".svg").toFile())
                .getDocumentElement();
        assertEquals(0, svg.getElementsByTagName("image").getLength());
        assertTrue(svg.getElementsByTagName("path").getLength() > 0);
        assertEquals(Integer.toString(map.getMaxX()),
                svg.getAttribute("data-map-width"));
        assertEquals(Integer.toString(map.getMaxY()),
                svg.getAttribute("data-map-height"));
        final Map<Location, TerrainType> terrain = map.getTerrainMap();
        final StringBuilder cells = new StringBuilder();
        for (int y = 1; y <= map.getMaxY(); y++) {
            for (int x = 1; x <= map.getMaxX(); x++) {
                cells.append(terrain
                        .getOrDefault(Location.of(x, y), TerrainType.OCEAN)
                        .getCode());
            }
        }
        final byte[] digest = MessageDigest.getInstance("SHA-256")
                .digest(cells.toString().getBytes(StandardCharsets.UTF_8));
        final StringBuilder hash = new StringBuilder();
        for (byte value : digest)
            hash.append(String.format("%02x", value & 255));
        assertEquals(hash.toString(), svg.getAttribute("data-terrain-sha256"),
                "Refresh the vector preview when bundled terrain changes");
        try (java.io.InputStream input = getClass()
                .getResourceAsStream("/images/free-play/" + file + ".png")) {
            assertNotNull(input);
            final java.awt.image.BufferedImage image = ImageIO.read(input);
            assertEquals(480, image.getWidth());
            assertEquals(288, image.getHeight());
        }
    }
}
