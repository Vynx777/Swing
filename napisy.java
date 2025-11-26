import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

class HTMLPanel extends JPanel {

    private final JTextArea textArea = new JTextArea();

    private final JEditorPane editorPane = new JEditorPane();

    public HTMLPanel() {
        super();
        setLayout(new BorderLayout());
        createPanels();
    }

    private void createPanels() {

        editorPane.setEditable(false);

        editorPane.setContentType("text/html");

        JButton actionButton = new JButton("Podgląd");
        actionButton.addActionListener(new ConvertListener());

        JPanel helpPanel = new JPanel();
        helpPanel.setLayout(new GridLayout(1, 2));
        textArea.setBackground(Color.lightGray);

        helpPanel.add(textArea);
        helpPanel.add(editorPane);

        this.add(helpPanel, BorderLayout.CENTER);
        this.add(actionButton, BorderLayout.SOUTH);
    }

    class ConvertListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {

            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    String text = textArea.getText();
                    editorPane.setText(text);
                    editorPane.revalidate();
                }
            });
        }
    }
}

class UserValidator {
    private static final String name = "tajniak";
    private static final String password = "1234";

    public static boolean authenticate(String name, String password) {
        if(UserValidator.name.equals(name) & UserValidator.password.equals(password))
            return true;
        else
            return false;
    }
}

class LoginListener implements ActionListener {
    private final JFrame frame;
    private LoginPanel loginPanel;

    public void setPanel(LoginPanel loginPanel) {
        this.loginPanel = loginPanel;
    }

    public LoginListener(JFrame frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String name = loginPanel.getName();
        String password = loginPanel.getPassword();
        if (UserValidator.authenticate(name, password)) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {

                    JPanel htmlPanel = new HTMLPanel();

                    frame.getContentPane().removeAll();

                    frame.add(htmlPanel);
                    frame.validate();
                }
            });
        }
    }
}

class LoginPanel extends JPanel {
    private JTextField nameField;
    private JPasswordField passField;
    private JButton loginButton;
    private LoginListener listener;

    public String getName() {
        return nameField.getText();
    }

    public String getPassword() {
        String password = "";
        char[] pass = passField.getPassword();
        for(int i=0; i<pass.length; i++) {
            password += pass[i];
        }
        return password;
    }

    public LoginPanel(LoginListener listener) {
        super();

        GridBagLayout gridBag = new GridBagLayout();
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.CENTER;
        gridBag.setConstraints(this, constraints);
        setLayout(gridBag);

        this.listener = listener;
        this.listener.setPanel(this);
        createComponents();
    }

    private void createComponents() {
        JLabel name = new JLabel("Name: ");
        JLabel password = new JLabel("Password: ");
        nameField = new JTextField();
        passField = new JPasswordField();

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(2, 2));
        inputPanel.add(name);
        inputPanel.add(nameField);
        inputPanel.add(password);
        inputPanel.add(passField);

        loginButton = new JButton("Zaloguj");
        loginButton.addActionListener(listener);

        JPanel parentPanel = new JPanel();
        parentPanel.setLayout(new BorderLayout());
        parentPanel.add(inputPanel, BorderLayout.CENTER);
        parentPanel.add(loginButton, BorderLayout.SOUTH);

        this.add(parentPanel);
    }
}

public class napisy extends JFrame {
    public napisy() {
        super("Komponenty tekstowe");
        LoginListener listener = new LoginListener(this);
        JPanel loginPanel = new LoginPanel(listener);
        add(loginPanel);

        setPreferredSize(new Dimension(600, 400));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }
}
