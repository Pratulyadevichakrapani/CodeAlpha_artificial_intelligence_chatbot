import java.awt.*;
import javax.swing.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatbotGUI() {

        // Frame settings
        setTitle("Java AI Chatbot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat display area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // Input area (bottom)
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("Send");

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        add(inputPanel, BorderLayout.SOUTH);

        // Action for sending message
        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());
    }

    private void sendMessage() {
        String userText = inputField.getText().trim();
        
        if (userText.isEmpty()) return;

        chatArea.append("You: " + userText + "\n");
        inputField.setText("");

        // Chatbot reply
        String botReply = getResponse(userText);
        chatArea.append("Bot: " + botReply + "\n\n");
    }

    private String getResponse(String msg) {
        msg = msg.toLowerCase();

        if (msg.contains("hello") || msg.contains("hi")) return "Hello! How can I help you?";
        if (msg.contains("how are you")) return "I’m doing great! Thanks for asking.";
        if (msg.contains("name")) return "I'm a simple Java AI Chatbot.";
        if (msg.contains("bye")) return "Goodbye! Have a great day!";

        return "Sorry, I didn’t understand that. Can you try again?";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatbotGUI gui = new ChatbotGUI();
            gui.setVisible(true);
        });
    }
}
