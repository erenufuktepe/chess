package view;

import javax.swing.*;
import java.awt.*;

public class ChessFrame extends JFrame {
    private static final String TITLE = "Chess";
    private static final int FRAME_WIDTH = 520;
    private static final int FRAME_HEIGHT = 550;

    public ChessFrame() {
        setTitle(TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setBackground(Color.BLACK);
        setLocationRelativeTo(null);
        add(new ChessPanel());
        setVisible(true);
    }
}
