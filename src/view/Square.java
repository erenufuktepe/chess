package view;

import model.Position;

import javax.swing.*;
import java.awt.*;

public class Square extends JButton {
    public static final int SIZE = 50;
    private static final Color HIGHLIGHT = Color.YELLOW;

    private final Position position;
    private final Color baseColor;

    public Square(Position position, Color baseColor) {
        this.position = position;
        this.baseColor = baseColor;
        setBounds((position.getColumn() + 1) * SIZE, (position.getRow() + 1) * SIZE, SIZE, SIZE);
        setBackground(baseColor);
    }

    public void setHighlighted(boolean highlighted) {
        setBackground(highlighted ? HIGHLIGHT : baseColor);
    }

    public Position getPosition() {
        return this.position;
    }
}
