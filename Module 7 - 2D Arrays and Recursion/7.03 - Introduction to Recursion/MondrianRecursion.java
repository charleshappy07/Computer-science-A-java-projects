/**
 * MondrianRecursion.java
 * Introduction to Recursion Project - Module 7
 *
 * Creates an image in the Neoplasticism (Mondrian) style using a recursive
 * design algorithm: repeatedly divide the canvas into smaller rectangles
 * with horizontal or vertical lines, then fill some regions with primary
 * colors (red, yellow, blue) and neutrals (black, white, gray).
 *
 * Recursion: divideRectangle() splits one rectangle into two, then calls
 * itself on each smaller rectangle until the base case (minimum size) is reached.
 */

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.Random;

public class MondrianRecursion extends JPanel {

    private static final int WIDTH = 600;
    private static final int HEIGHT = 600;
    private static final int MIN_SIZE = 50;       // Base case: stop dividing below this
    private static final double COLOR_RATIO = 1.0 / 3.0;  // ~1 part color to 2 parts white (2:1 ratio)
    private static final Color[] COLORS = {
        Color.WHITE, Color.WHITE, Color.WHITE,  // More white to meet 2:1
        new Color(240, 240, 240),               // Light gray
        Color.RED, Color.BLUE, Color.YELLOW,
        Color.BLACK, new Color(128, 128, 128)   // Gray
    };
    private static final int LINE_THICKNESS = 3;

    private Random rand;
    private Graphics2D g2;

    public MondrianRecursion() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.WHITE);
        rand = new Random(42);  // Fixed seed for reproducible "no symmetry" layout
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        divideRectangle(20, 20, WIDTH - 40, HEIGHT - 40, rand, g2);
        g2.dispose();
    }

    /**
     * Recursive method: divide a rectangle with a line, then recurse on each part.
     * Base case: rectangle too small to divide → fill it with a color (or white).
     * Recursive case: draw a horizontal or vertical line, then call divideRectangle
     * on both resulting rectangles.
     */
    private void divideRectangle(int x, int y, int w, int h, Random r, Graphics2D gr) {
        if (w < MIN_SIZE || h < MIN_SIZE) {
            fillRegion(x, y, w, h, r, gr);
            return;
        }
        boolean splitHorizontal = r.nextBoolean();
        if (splitHorizontal && h > MIN_SIZE * 2) {
            int split = MIN_SIZE + r.nextInt(Math.max(1, h - 2 * MIN_SIZE));
            drawLine(x, y + split, x + w, y + split, gr);
            divideRectangle(x, y, w, split, r, gr);
            divideRectangle(x, y + split, w, h - split, r, gr);
        } else if (w > MIN_SIZE * 2) {
            int split = MIN_SIZE + r.nextInt(Math.max(1, w - 2 * MIN_SIZE));
            drawLine(x + split, y, x + split, y + h, gr);
            divideRectangle(x, y, split, h, r, gr);
            divideRectangle(x + split, y, w - split, h, r, gr);
        } else {
            fillRegion(x, y, w, h, r, gr);
        }
    }

    private void drawLine(int x1, int y1, int x2, int y2, Graphics2D gr) {
        gr.setColor(Color.BLACK);
        gr.setStroke(new BasicStroke(LINE_THICKNESS));
        gr.drawLine(x1, y1, x2, y2);
    }

    private void fillRegion(int x, int y, int w, int h, Random r, Graphics2D gr) {
        if (r.nextDouble() < COLOR_RATIO) {
            gr.setColor(COLORS[4 + r.nextInt(5)]);
        } else {
            gr.setColor(COLORS[r.nextInt(4)]);
        }
        gr.fillRect(x + 1, y + 1, w - 2, h - 2);
    }

    public BufferedImage getImage() {
        BufferedImage img = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D gr = img.createGraphics();
        gr.setColor(Color.WHITE);
        gr.fillRect(0, 0, WIDTH, HEIGHT);
        gr.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        divideRectangle(20, 20, WIDTH - 40, HEIGHT - 40, new Random(42), gr);
        gr.dispose();
        return img;
    }

    public static void main(String[] args) {
        MondrianRecursion panel = new MondrianRecursion();

        // Save image with a name that reflects purpose (Neoplasticism / recursive design)
        String filename = "Neoplasticism_Recursive_Design.png";
        File out = new File(filename);
        try {
            ImageIO.write(panel.getImage(), "png", out);
            System.out.println("Saved: " + out.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Could not save image: " + e.getMessage());
        }

        // Also display in a window so you can view or take a screenshot
        JFrame frame = new JFrame("Mondrian-Style Art (Recursive Design)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
