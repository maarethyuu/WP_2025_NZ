import java.awt.*;
import javax.swing.*;

public class View extends JFrame {
    private final DisplaySubject displaySubject = new DisplaySubject();

    final private JButton button_1 = new JButton("1");
    private final JButton button_2 = new JButton("2");
    private final JButton button_3 = new JButton("3");
    private final JButton button_4 = new JButton("4");
    private final JButton button_5 = new JButton("5");
    private final JButton button_6 = new JButton("6");
    private final JButton button_7 = new JButton("7");
    private final JButton button_8 = new JButton("8");
    private final JButton button_9 = new JButton("9");
    private final JButton button_0 = new JButton("0");
    private final JButton button_C = new JButton("C");
    private final JButton buttonMinus = new JButton("-");
    private final JButton buttonPlus = new JButton("+");
    private final JButton buttonDivide = new JButton("/");
    private final JButton buttonMultiply = new JButton("*");
    private final JButton buttonEquals = new JButton("=");
    private final JButton button_BACKSPACE = new JButton("<-");
    
    private final JTextField textScreen;

    public View() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel mainPanel = new JPanel(new BorderLayout());
        textScreen = new JTextField();
        textScreen.setEditable(false);
        textScreen.setHorizontalAlignment(JTextField.RIGHT);
        textScreen.setBackground(Color.WHITE);
        mainPanel.add("North", textScreen);

        JPanel buttonPanel = new JPanel(new GridLayout(6,4));
        buttonPanel.add(new JLabel());
        buttonPanel.add(new JLabel()); 
        buttonPanel.add(new JLabel()); 
        buttonPanel.add(new JLabel()); 
        
        buttonPanel.add(button_7);
        buttonPanel.add(button_8);
        buttonPanel.add(button_9);
        buttonPanel.add(buttonMinus);
        buttonPanel.add(button_4);
        buttonPanel.add(button_5);
        buttonPanel.add(button_6);
        buttonPanel.add(buttonPlus);
        buttonPanel.add(button_1);
        buttonPanel.add(button_2);
        buttonPanel.add(button_3);
        buttonPanel.add(buttonMultiply);
        buttonPanel.add(button_C);
        buttonPanel.add(button_0);
        buttonPanel.add(button_BACKSPACE);
        buttonPanel.add(buttonDivide);
        buttonPanel.add(new JLabel()); 
        buttonPanel.add(new JLabel()); 
        buttonPanel.add(new JLabel()); 
        buttonPanel.add(buttonEquals);
        
        mainPanel.add("Center", buttonPanel);

        setContentPane(mainPanel);
        pack();
        setVisible(true);

    
    }

    public String getText() {
        return textScreen.getText();
    }

    public void setText(String text) {
        textScreen.setText(text);
        displaySubject.setDisplayText(text);
    }

    public JButton[] getNumberButtons() {
        return new JButton[] {button_0, button_1, button_2, button_3, button_4, button_5, button_6, button_7, button_8, button_9};
    }

    public JButton getButtonPlus() {
        return buttonPlus;
    }

    public JButton getButtonMinus() {
        return buttonMinus;
    }

    public JButton getButtonMultiply() {
        return buttonMultiply;
    }

    public JButton getButtonDivide() {
        return buttonDivide;
    }

    public JButton getButtonEquals() {
        return buttonEquals;
    }

    public JButton getButtonClear() {
        return button_C;
    }

    public JButton getButtonBackspace() {
        return button_BACKSPACE;
    }

    public JButton getButton_5() {
        return button_5;
    }

    public void addDisplayObserver(DisplayObserver observer) {
        displaySubject.addObserver(observer);
    }
}