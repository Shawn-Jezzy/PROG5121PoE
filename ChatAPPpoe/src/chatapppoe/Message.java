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
import org.json.simple.parser.ParseException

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

    // Load existing messages before adding new ones
    @SuppressWarnings("unchecked")
    public void loadExistingMessages() {
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader("messages.json")) {
            Object obj = parser.parse(reader);
            storedMessages = (JSONArray) obj;
        } catch (Exception e) {
            storedMessages = new JSONArray(); // create new if none exist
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
        loadExistingMessages(); // keep previous messages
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
        try {
            int numMessages = Integer.parseInt(
                    JOptionPane.showInputDialog("How many messages would you like to send?")
            );

            for (int i = 1; i <= numMessages; i++) {
                JOptionPane.showMessageDialog(null, "Creating message " + i + " of " + numMessages);

                String id = String.format("%010d", new Random().nextInt(999999999));
                this.messageID = id;

                String cell = JOptionPane.showInputDialog("Enter recipient number (+27 followed by up to 9 digits):");
                if (!checkRecipientCell(cell)) {
                    JOptionPane.showMessageDialog(null, "Invalid cell number. Must start with '+27' and be up to 12 chars.");
                    i--;
                    continue;
                }
                this.recipientCell = cell;

                String msg = JOptionPane.showInputDialog("Enter your message (under 250 chars, min 50):");
                if (msg.length() > 250) {
                    JOptionPane.showMessageDialog(null, "Message exceeds 250 characters by " + (msg.length() - 250) + ".");
                    i--;
                    continue;
                } else if (msg.length() < 50) {
                    JOptionPane.showMessageDialog(null, "Message too short. Must be at least 50 characters.");
                    i--;
                    continue;
                }

                this.messageText = msg;
                this.messageHash = createMessageHash(i);

                String action = JOptionPane.showInputDialog("""
                                                            Select an option:
                                                            1. Send Message
                                                            2. Disregard Message
                                                            3. Store Message to send later""");

                switch (action) {
                    case "1" -> {
                        JOptionPane.showMessageDialog(null, "Message successfully sent!");
                        numMessagesSent++;
                    }
                    case "2" -> {
                        JOptionPane.showMessageDialog(null, "Message disregarded.");
                        continue;
                    }
                    case "3" -> {
                        storeMessage();
                        JOptionPane.showMessageDialog(null, "Message successfully stored.");
                    }
                    default -> JOptionPane.showMessageDialog(null, "Invalid selection.");
                }

                JOptionPane.showMessageDialog(null,
                        "Message ID: " + messageID
                        + "\nMessage Hash: " + messageHash
                        + "\nRecipient: " + recipientCell
                        + "\nMessage: " + messageText);
            }

            JOptionPane.showMessageDialog(null, "Total messages sent: " + numMessagesSent);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }  
    
}
