/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppoe;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import javax.swing.JOptionPane;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


/**
 *
 * @author RC_Student_Lab
 */
public class Message {
   public String messageID;
    public String recipientCell;
    public String messageText;
    public String messageHash;
    public static int numMessagesSent = 0;
    public static JSONArray storedMessages = new JSONArray();

    
    @SuppressWarnings("unchecked")
    public void loadExistingMessages() {
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader("messages.json")) {
            Object obj = parser.parse(reader);
            storedMessages = (JSONArray) obj;
        } catch (Exception e) {
            storedMessages = new JSONArray(); 
        }
    }

    public boolean checkMessageID(String id) {
        return id != null && id.matches("\\d{10}");
    }

    public boolean checkRecipientCell(String cell) {
        return cell != null && cell.startsWith("+27") && cell.length() <= 12;
    }

    public String createMessageHash(int msgNum) {
        String firstTwo = messageID.substring(0, 2);
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        messageHash = firstTwo + ":" + msgNum + ":" + firstWord + lastWord;
        return messageHash;
    }

    @SuppressWarnings("unchecked")
    public void storeMessage() {
        loadExistingMessages(); 
        JSONObject msgObject = new JSONObject();
        msgObject.put("MessageID", messageID);
        msgObject.put("RecipientCell", recipientCell);
        msgObject.put("MessageText", messageText);
        msgObject.put("MessageHash", messageHash);

        storedMessages.add(msgObject);

        try (FileWriter file = new FileWriter("messages.json")) {
            file.write(storedMessages.toJSONString());
            file.flush();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving message: " + e.getMessage());
        }
    }

    public void showStoredMessages() throws ParseException {
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader("messages.json")) {
            Object obj = parser.parse(reader);
            JSONArray messages = (JSONArray) obj;
            if (messages.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No stored messages found.");
                return;
            }

            StringBuilder sb = new StringBuilder("Stored Messages:\n\n");
            for (Object o : messages) {
                JSONObject msg = (JSONObject) o;
                sb.append("ID: ").append(msg.get("MessageID")).append("\n")
                  .append("Recipient: ").append(msg.get("RecipientCell")).append("\n")
                  .append("Hash: ").append(msg.get("MessageHash")).append("\n")
                  .append("Message: ").append(msg.get("MessageText")).append("\n\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "No messages found (messages.json missing).");
        }
    }

 public void runMessageFeature() {

        MessageArrays manager = new MessageArrays();

        try {
            int num = Integer.parseInt(JOptionPane.showInputDialog("How many messages do you want to send?"));

            for (int i = 1; i <= num; i++) {

                messageID = String.format("%010d", new Random().nextInt(999999999));

                recipientCell = JOptionPane.showInputDialog("Enter recipient (+27...):");
                if (!checkRecipientCell(recipientCell)) {
                    JOptionPane.showMessageDialog(null, "Invalid number.");
                    i--;
                    continue;
                }

                messageText = JOptionPane.showInputDialog("Enter message (50–250 chars):");
                if (messageText.length() < 50) {
                    JOptionPane.showMessageDialog(null, "Too short.");
                    i--;
                    continue;
                }
                if (messageText.length() > 250) {
                    JOptionPane.showMessageDialog(null, "Too long.");
                    i--;
                    continue;
                }

                createMessageHash(i);

                String choice = JOptionPane.showInputDialog("""
                                                            1. Send Message
                                                            2. Disregard
                                                            3. Store for Later""");

                switch (choice) {

                    case "1" -> {
                        manager.addSentMessage(messageID, messageHash,
                            "Recipient: " + recipientCell + "\nMessage: " + messageText);

                        numMessagesSent++;
                        JOptionPane.showMessageDialog(null, "Message sent!");
                    }

                    case "2" -> {
                        manager.addDisregardedMessage("Recipient: " + recipientCell + "\nMessage: " + messageText);
                        JOptionPane.showMessageDialog(null, "Message disregarded.");
                        continue;
                    }

                    case "3" -> {
                        storeMessage();
                        manager.addStoredMessage("Recipient: " + recipientCell + "\nMessage: " + messageText);
                        JOptionPane.showMessageDialog(null, "Message stored.");
                    }

                    default -> JOptionPane.showMessageDialog(null, "Invalid.");
                }
            }

            JOptionPane.showMessageDialog(null, "Total messages sent: " + numMessagesSent);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}