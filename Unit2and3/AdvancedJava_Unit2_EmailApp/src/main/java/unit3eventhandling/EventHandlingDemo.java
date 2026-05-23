package unit3eventhandling;

import javax.swing.*;
import java.awt.event.*;

public class EventHandlingDemo extends JFrame implements ActionListener, MouseListener {

    JLabel lblMessage;
    JLabel lblMouse;
    JButton button;

    public EventHandlingDemo() {

        setTitle("Unit 3 - Event Handling Demo");
        setSize(500, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label for button event
        lblMessage = new JLabel("Click the button");
        lblMessage.setBounds(180, 30, 250, 30);
        add(lblMessage);

        // Button for click event
        button = new JButton("Click Me");
        button.setBounds(180, 70, 120, 40);
        button.addActionListener(this);
        add(button);

        // Label for mouse coordinates
        lblMouse = new JLabel("Click anywhere inside window");
        lblMouse.setBounds(130, 150, 300, 30);
        add(lblMouse);

        // Mouse listener for frame
        addMouseListener(this);

        setVisible(true);
    }

    // Button click event
    @Override
    public void actionPerformed(ActionEvent e) {
        lblMessage.setText("Button Clicked Successfully!");
    }

    // Mouse click event
    @Override
    public void mouseClicked(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        lblMouse.setText("Mouse Clicked at X: " + x + " Y: " + y);
    }

    // Unused mouse events
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new EventHandlingDemo();
    }
}