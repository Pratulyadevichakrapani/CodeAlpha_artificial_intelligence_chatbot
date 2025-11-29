import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class ChatbotGUI extends JFrame {
private Chatbot chatbot;
private JTextArea chatArea;
private JTextField inputField;


public ChatbotGUI() {
chatbot = new Chatbot();


setTitle("Java AI Chatbot");
setSize(500, 600);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLayout(new BorderLayout());


chatArea = new JTextArea();
chatArea.setEditable(false);
chatArea.setLineWrap(true);
add(new JScrollPane(chatArea), BorderLayout.CENTER);


inputField = new JTextField();
add(inputField, BorderLayout.SOUTH);


inputField.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
String userText = inputField.getText();
chatArea.append("You: " + userText + "\n");
chatArea.append("Bot: " + chatbot.getResponse(userText) + "\n\n");
inputField.setText("");
}
});
}


public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
new ChatbotGUI().setVisible(true);
});
}
}
