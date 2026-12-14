package view;

import model.pieces.Piece;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;

public class PieceIcons {
    private static final String PATH = "/assets/pieces/";

    private final int size;
    private final Map<String, Icon> cache = new HashMap<>();

    public PieceIcons(int size) {
        this.size = size;
    }

    public Icon iconFor(Piece piece) {
        String path = PATH + (piece.isWhite() ? "white" : "black") + "/" + piece.getType().name().toLowerCase() + ".png";
        return cache.computeIfAbsent(path, this::load);
    }

    private Icon load(String path) {
        try (InputStream stream = PieceIcons.class.getResourceAsStream(path)) {
            if (stream == null) {
                throw new IllegalStateException("Missing piece image: " + path);
            }
            Image image = ImageIO.read(stream);
            return new ImageIcon(image.getScaledInstance(size, size, Image.SCALE_SMOOTH));
        } catch (IOException exception) {
            throw new UncheckedIOException("Cannot read piece image: " + path, exception);
        }
    }
}
