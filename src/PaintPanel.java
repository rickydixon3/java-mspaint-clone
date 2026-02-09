import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
     
public class PaintPanel extends JPanel implements MouseListener, MouseMotionListener {

    private final Stack<Stack<Point>> lines = new Stack<>();
    private Stack<Point> currentLine = new Stack<>();
    private final Stack<Integer> lineThicknesses = new Stack<>();
    private final Stack<Color> lineColors = new Stack<>();

    private boolean isDrawing = false;
    private Color strokeColor = Color.black;
    private int thickness = 5;

    // Back Log Data
    private final Stack<Stack<Point>> backlogLines = new Stack<>();
    private final Stack<Integer> backlogLineThicknesses = new Stack<>();
    private final Stack<Color> backlogLineColors = new Stack<>();

    // Constructor
    PaintPanel() {
        this.setBackground(Color.white);
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    // Drawing Method
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;

        for (int i = 0; i < lines.size(); i++) {
            g2D.setStroke(new BasicStroke(lineThicknesses.get(i),BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2D.setColor(lineColors.get(i));
            Stack<Point> line = lines.get(i);

            for (int j = 0; j < line.size() - 1; j++) {
                Point p1 = line.get(j);
                Point p2 = line.get(j + 1);
                g2D.drawLine(p1.x, p1.y, p2.x, p2.y);
 
            }
        }
        if (isDrawing) {
            for (int i = 0; i < currentLine.size() - 1; i++) {
                g2D.setColor(strokeColor);
                g2D.setStroke(new BasicStroke(thickness, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                Point p1 = currentLine.get(i);
                Point p2 = currentLine.get(i + 1);
                g2D.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }
 
    @Override
    public void mousePressed(MouseEvent e) {
        if (!isDrawing) {
            isDrawing = true;
            currentLine = new Stack<>();
            currentLine.push(e.getPoint());
            clearBackLog(); // Starts new drawing session
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (isDrawing) {
            currentLine.push(e.getPoint());
            repaint();
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        isDrawing = false;
        lines.push(currentLine);
        lineThicknesses.push(thickness);
        lineColors.push(strokeColor);
    }

    public void clearCanvas() {
        lines.clear();
        lineThicknesses.clear();
        lineColors.clear();
        repaint();
    }

    public void setThickness(int thickness) {
        this.thickness = thickness;
    }

    public void setColor(Color color) {
        this.strokeColor = color;
    }

    public Color getColor() {
        return strokeColor;
    }

    public void undo() {
        if (!lines.empty() && !lineColors.empty() && !lineThicknesses.empty()) {
        // Saving Data
        backlogLines.push(lines.peek());
        backlogLineColors.push(lineColors.peek());
        backlogLineThicknesses.push(lineThicknesses.peek());

        lines.pop();
        lineColors.pop();
        lineThicknesses.pop();

        repaint();
        System.out.println("Undo");
        } else {
            System.out.println("No Lines");
        }
    }

    public void redo() {
        if (!backlogLines.empty() && !backlogLines.empty() && !backlogLineThicknesses.empty()) {
            lines.push(backlogLines.peek());
            lineColors.push(backlogLineColors.peek());
            lineThicknesses.push(backlogLineThicknesses.peek());

            backlogLines.pop();
            backlogLineColors.pop();
            backlogLineThicknesses.pop();

            repaint();
            System.out.println("Redo");
        } else {
            System.out.println("No data to draw");
        }
    }

    public void clearBackLog() {
        backlogLines.clear();
        backlogLineColors.clear();
        backlogLineThicknesses.clear();
    }

    // Unimplemented Methods
    @Override
    public void mouseClicked(MouseEvent e) {}
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
    @Override
    public void mouseMoved(MouseEvent e) {}
}