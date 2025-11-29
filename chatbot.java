import java.util.HashMap;
import java.util.Scanner;


public class Chatbot {
private HashMap<String, String> faq;


public Chatbot() {
faq = new HashMap<>();
trainBot();
}


private void trainBot() {
faq.put("hi", "Hello! How can I help you today?");
faq.put("hello", "Hi there! What would you like to know?");
faq.put("how are you", "I'm functioning at optimal capacity! Thanks for asking.");
faq.put("what is java", "Java is a high-level, object-oriented programming language.");
faq.put("bye", "Goodbye! Have a great day.");
}


public String getResponse(String userInput) {
userInput = userInput.toLowerCase().trim();


for (String key : faq.keySet()) {
if (userInput.contains(key)) {
return faq.get(key);
}
}
return "I'm not trained on that yet, but I'm learning every day!";
}


public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Chatbot bot = new Chatbot();
System.out.println("AI Chatbot Activated! Type 'bye' to exit.");


while (true) {
System.out.print("You: ");
String input = sc.nextLine();
System.out.println("Bot: " + bot.getResponse(input));


if (input.equalsIgnoreCase("bye")) break;
}
}
}
