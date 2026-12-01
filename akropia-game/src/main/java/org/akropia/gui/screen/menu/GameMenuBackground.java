package org.akropia.gui.screen.menu;

import org.akropia.gui.ColorScheme;
import org.akropia.gui.GuiColors;
import org.akropia.gui.background.AbstractAnimatedBackground;
import org.akropia.gui.image.ImageProvider;

import com.google.inject.Inject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class GameMenuBackground extends AbstractAnimatedBackground {

    /** Equal fixed sky and ground bands, in logical pixels. */
    public static final int EDGE_HEIGHT = 100;

    /** Bottom of the sun's ink contour, shared with the opening title. */
    public static final int SUN_BOTTOM = 86;

    /** Water and ground beneath the light opening subpages. */
    public static final int COAST_HEIGHT = 72;

    private boolean lightCoast;

    private final Image sun;
    private final Image boundary;
    private final Image bird;
    private final Color sky;
    private final Color sea;
    private final Color ground;
    private final ScaleLinear moving = new ScaleLinear(-400, 800);

    @Inject
    public GameMenuBackground(final ImageProvider images,
            final ColorScheme colors) {
        sun = images.getImage("menu-sun.png");
        boundary = images.getImage("menu-boundary.png");
        bird = images.getImage("bird.png");
        sky = colors.getColor(GuiColors.SKY_1);
        sea = colors.getColor(GuiColors.SEA_1);
        ground = colors.getColor(GuiColors.GRASS_1);
    }

    @Override
    public void paint(final GraphicsContext gc) {
        final double width = getCanvas().getWidth();
        final double height = getCanvas().getHeight();
        if (width > 10000 || height > 10000) {
            return;
        }
        final double seaTop = lightCoast
                ? Math.max(EDGE_HEIGHT, height - COAST_HEIGHT)
                : EDGE_HEIGHT;
        final double seaBottom = Math.max(seaTop,
                height - (lightCoast ? 16 : EDGE_HEIGHT));
        gc.setFill(sky);
        gc.fillRect(0, 0, width, height);
        gc.setFill(sea);
        gc.fillRect(0, seaTop, width, seaBottom - seaTop);
        gc.setFill(ground);
        gc.fillRect(0, seaBottom, width, height - seaBottom);
        for (double x = 0; x < width; x += boundary.getWidth()) {
            gc.drawImage(boundary, x, seaTop - 3);
            gc.drawImage(boundary, x, seaBottom - 3);
        }
        final double right = (width + Math.min(1440, width)) / 2 - 16;
        // The light pages show the sun without a reflection across the form.
        gc.save();
        gc.beginPath();
        gc.rect(0, 0, width, lightCoast ? EDGE_HEIGHT : seaBottom - 3);
        gc.clip();
        gc.drawImage(sun, right - 89, 12);
        gc.restore();
        gc.drawImage(bird, (width - 781) / 2 + moving.getNext(), 12, 80, 45);
    }

    public void showLightCoast() {
        lightCoast = true;
    }
}
