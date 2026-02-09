import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class PaintFrame extends JFrame implements ActionListener, ChangeListener {

    public static void main(String[] args) {
        new PaintFrame();
    }

    //Painting Panel
    PaintPanel paintPanel;

    JSlider slider;
    JLabel labelThickness;
    JButton eraserButton;
    JButton clearButton;
    JButton colorChooser;
    JButton redoButton;
    JButton undoButton;

    // Color Pallete 
    JButton blackButton;
    JButton blueButton;
    JButton redButton;
    JButton greenButton;
    JButton yellowButton;
    JButton orangeButton;
    JButton purpleButton;
    JButton brownButton;
    JButton grayButton;
    JButton pinkButton;
    
    PaintFrame() {
        // Frame
        this.setTitle("Java Paint");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setResizable(true);
        this.setMinimumSize(new Dimension(800,500));

        // Paint Panel
        paintPanel = new PaintPanel();
        paintPanel.setPreferredSize(new Dimension(1600,900));
        JScrollPane paintScrollPane = new JScrollPane(paintPanel);
        paintScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        paintScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        this.add(paintScrollPane, BorderLayout.CENTER);

        // Side Panel
        JPanel sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(140,100));
        sidePanel.setBackground(new Color(238,238,238));
        sidePanel.setLayout(null);

        // Brush Thickness Slider
        slider = new JSlider(1,100,5);
        slider.setPaintTicks(true);
        slider.setOrientation(SwingConstants.VERTICAL);
        slider.setBounds(91,5,50,250);
        slider.addChangeListener(this);
        sidePanel.add(slider);

        // Brush Thickness Label
        labelThickness = new JLabel();
        labelThickness.setText(slider.getValue() + " px");
        labelThickness.setBounds(94,240,88,35);
        labelThickness.setFont(new Font("SF Pro",Font.PLAIN,12));
        sidePanel.add(labelThickness);

        // More Colors Button
        ImageIcon colorsIcon = new ImageIcon(PaintFrame.class.getResource("/images/colorPalette.png"));
        Image colorsImg = colorsIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        colorChooser = new JButton(new ImageIcon(colorsImg));
        colorChooser.setFocusable(false);
        colorChooser.addActionListener(this);
        colorChooser.setBounds(0,190,88,35);
        sidePanel.add(colorChooser);

        // Eraser Button
        ImageIcon eraserIcon = new ImageIcon(PaintFrame.class.getResource("/images/eraser.png"));
        Image eraserImg = eraserIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        eraserButton = new JButton(new ImageIcon(eraserImg));
        eraserButton.addActionListener(this);
        eraserButton.setBounds(0,225,88,35);
        sidePanel.add(eraserButton);

        // Redo Button
        ImageIcon redoIcon = new ImageIcon(PaintFrame.class.getResource("/images/redo.png"));
        Image redoImg = redoIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        redoButton = new JButton(new ImageIcon(redoImg));
        redoButton.addActionListener(this);
        redoButton.setBounds(45,260,45,35);
        redoButton.setFocusable(false);
        sidePanel.add(redoButton);

        // Undo Button 
        ImageIcon undoIcon = new ImageIcon(PaintFrame.class.getResource("/images/undo.png"));
        Image undoImg = undoIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        undoButton = new JButton(new ImageIcon(undoImg));
        undoButton.addActionListener(this);
        undoButton.setBounds(0,260,45,35);
        undoButton.setFocusable(false);
        sidePanel.add(undoButton);

        // Clear Button
        clearButton = new JButton("Clear");
        clearButton.setFocusable(false);
        clearButton.addActionListener(this);
        clearButton.setBounds(0,295,88,35);
        sidePanel.add(clearButton);

        // Color Buttons

        // Black
        blackButton = new JButton();
        colorButtonPreset(blackButton, Color.black);
        // Blue
        blueButton = new JButton();
        colorButtonPreset(blueButton, Color.blue);
        // Red
        redButton = new JButton();
        colorButtonPreset(redButton, Color.red);
        // Green
        greenButton = new JButton();
        colorButtonPreset(greenButton, Color.green);
        // Yellow
        yellowButton = new JButton();
        colorButtonPreset(yellowButton, Color.yellow);
        // Orange
        orangeButton = new JButton();
        colorButtonPreset(orangeButton, Color.orange);
        // Purple
        purpleButton = new JButton();
        colorButtonPreset(purpleButton, new Color(128, 0,128));
        // Brown
        brownButton = new JButton();
        colorButtonPreset(brownButton, new Color(123,63,0));
        // Gray
        grayButton = new JButton();
        colorButtonPreset(grayButton, Color.gray);
        // Pink
        pinkButton = new JButton();
        colorButtonPreset(pinkButton, Color.pink);

        JPanel colorContainer = new JPanel();
        JPanel colorPalette = new JPanel(new GridLayout(5,2,5,5));
        colorPalette.add(blackButton);
        colorPalette.add(blueButton);
        colorPalette.add(redButton);
        colorPalette.add(greenButton);
        colorPalette.add(yellowButton);
        colorPalette.add(orangeButton);
        colorPalette.add(purpleButton);
        colorPalette.add(brownButton);
        colorPalette.add(grayButton);
        colorPalette.add(pinkButton);
        colorPalette.setPreferredSize(new Dimension(80,180));

        colorContainer.add(colorPalette);
        colorContainer.setBounds(5,2,80,200);

        sidePanel.add(colorContainer);
        this.add(sidePanel, BorderLayout.WEST);

        // Window Visibility
        this.setVisible(true);
    }

    // Creates Settings For Color Buttons
    public void colorButtonPreset(JButton colorButton, Color color) {
        colorButton.setBackground(color);
        colorButton.setOpaque(true);
        colorButton.setBorderPainted(false);
        colorButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==blackButton) {
            paintPanel.setColor(Color.black);
            System.out.println("Selected Black");
        } else if (e.getSource()==blueButton) {
            paintPanel.setColor(Color.blue);
            System.out.println("Selectd Blue");
        } else if (e.getSource()==redButton) {
            paintPanel.setColor(Color.red);
            System.out.println("Selected Red");
        } else if (e.getSource()==greenButton) {
            paintPanel.setColor(Color.green);
            System.out.println("Selected Green");
        } else if(e.getSource()==yellowButton) {
            paintPanel.setColor(Color.yellow);
            System.out.println("Selected Yellow");
        } else if (e.getSource()==orangeButton) {
            paintPanel.setColor(Color.orange);
            System.out.println("Selected Orange");
        } else if (e.getSource()==purpleButton) {
            paintPanel.setColor(new Color(128,0,128));
            System.out.println("Selected Purple");
        } else if(e.getSource()==brownButton) {
            paintPanel.setColor(new Color(123, 63,0));
            System.out.println("Selected Brown");
        } else if (e.getSource()==grayButton) {
            paintPanel.setColor(Color.gray);
            System.out.println("Selected Gray");
        } else if (e.getSource()==pinkButton) {
            paintPanel.setColor(Color.pink);
            System.out.println("Selected Pink");
        } else if (e.getSource()==eraserButton) {
            paintPanel.setColor(Color.white);
            System.out.println("Selected Eraser");
        } else if (e.getSource()==clearButton) {
            paintPanel.clearCanvas();
            System.out.println("Cleared Canvas");
        } else if (e.getSource()==colorChooser) {
            Color theColor = JColorChooser.showDialog(null, "Choose color", paintPanel.getColor());
            paintPanel.setColor(theColor);
            System.out.println("Selected Custom Color");
        } else if (e.getSource()==undoButton) {
            paintPanel.undo();
        } else if (e.getSource()==redoButton) {
            paintPanel.redo();
        }
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        labelThickness.setText(slider.getValue() + " px");
        paintPanel.setThickness(slider.getValue());
    }
}