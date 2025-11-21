/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppoe;

import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_Lab
 */
public class MessageArrays {
 
public static ArrayList<String> sentMessages = new ArrayList<>();
    public static ArrayList<String> disregardedMessages = new ArrayList<>();
    public static ArrayList<String> storedMessages = new ArrayList<>();
    public static ArrayList<String> messageHashes = new ArrayList<>();
    public static ArrayList<String> messageIDs = new ArrayList<>();

    // Add sent message
    public void addSentMessage(String id, String hash, String text) {
        sentMessages.add(text);
        messageHashes.add(hash);
        messageIDs.add(id);
    }

    public void addDisregardedMessage(String msg) {
        disregardedMessages.add(msg);
    }

    public void addStoredMessage(String msg) {
        storedMessages.add(msg);
    }

    // Display all sent messages
    public void displaySentMessages() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== SENT MESSAGES ===\n\n");
        for (String msg : sentMessages) sb.append(msg).append("\n\n");

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // Display longest message
    public void displayLongestMessage() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages.");
            return;
        }

        String longest = sentMessages.get(0);

        for (String msg : sentMessages)
            if (msg.length() > longest.length())
                longest = msg;

        JOptionPane.showMessageDialog(null, "Longest Message:\n\n" + longest);
    }

    // Search message by ID
    public void searchByMessageID(String id) {

        for (int i = 0; i < messageIDs.size(); i++) {
            if (messageIDs.get(i).equals(id)) {

                JOptionPane.showMessageDialog(null,
                        "Message Found:\n\n" +
                        "Hash: " + messageHashes.get(i) +
                        "\nMessage:\n" + sentMessages.get(i));
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "No message found for that ID.");
    }

    // Search messages for a recipient
    public void searchAllByRecipient(String cell) {
        StringBuilder sb = new StringBuilder();

        for (String m : sentMessages)
            if (m.contains(cell)) sb.append(m).append("\n\n");

        for (String m : storedMessages)
            if (m.contains(cell)) sb.append(m).append("\n\n");

        if (sb.length() == 0)
            JOptionPane.showMessageDialog(null, "No messages found.");
        else
            JOptionPane.showMessageDialog(null, sb.toString());
    }

    // Delete by message hash
    public void deleteMessageByHash(String hash) {

        Iterator<String> hashIT = messageHashes.iterator();
        Iterator<String> msgIT = sentMessages.iterator();
        Iterator<String> idIT = messageIDs.iterator();

        while (hashIT.hasNext()) {
            String h = hashIT.next();
            String msg = msgIT.next();
            String id = idIT.next();

            if (h.equals(hash)) {
                hashIT.remove();
                msgIT.remove();
                idIT.remove();

                JOptionPane.showMessageDialog(null,
                        "Message deleted:\n\n" + msg);
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Hash not found.");
    }

    // Report for all messages
    public void displayReport() {

        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages to report.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== FULL MESSAGE REPORT ===\n\n");

        for (int i = 0; i < sentMessages.size(); i++) {
            sb.append("Message ").append(i + 1).append(":\n")
                    .append("ID: ").append(messageIDs.get(i)).append("\n")
                    .append("Hash: ").append(messageHashes.get(i)).append("\n")
                    .append("Message: ").append(sentMessages.get(i)).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }
}    

