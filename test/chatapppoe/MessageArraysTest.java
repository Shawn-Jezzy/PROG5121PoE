/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package chatapppoe;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author RC_Student_Lab
 */
public class MessageArraysTest {
    
    MessageArrays msg = new MessageArrays();

    public void loadTestData() {

        // Test Data Message 1
        msg.addSentMessage(
            "+27834557896", 
            "HASH001", 
            "+27834557896 : Did you get the cake?"
        );

        // Test Data Message 2
        msg.addStoredMessage(
            "+27838884567 : Where are you? You are late! I have asked you to be on time."
        );

        // Test Data Message 3
        msg.addDisregardedMessage(
            "+27834484567 : Yohoooo, I am at your gate."
        );

        // Test Data Message 4
        msg.addSentMessage(
            "0838884567",
            "HASH004",
            "0838884567 : It is dinner time !"
        );

        // Test Data Message 5
        msg.addStoredMessage(
            "+27838884567 : Ok, I am leaving without you."
        );
    }
    
    @Test
    public void testSentMessagesCorrectlyPopulated() {
        loadTestData();

        assertEquals(2, MessageArrays.sentMessages.size());
        assertEquals("Did you get the cake?",
            MessageArrays.sentMessages.get(0).split(" : ")[1]);
        assertEquals("It is dinner time !",
            MessageArrays.sentMessages.get(1).split(" : ")[1]);
    }
    
    // 2. DISPLAY LONGEST MESSAGE TEST
    @Test
    public void testLongestMessage() {
        loadTestData();

        String longest = "";
        for (String s : MessageArrays.storedMessages) {
            if (s.length() > longest.length()) longest = s;
        }

        assertEquals(
            "+27838884567 : Where are you? You are late! I have asked you to be on time.",
            longest
        );
    }
    
    // 3. SEARCH BY MESSAGE ID (Test 4)
    @Test
    public void testSearchByMessageID() {
        loadTestData();

        int index = MessageArrays.messageIDs.indexOf("0838884567");
        assertEquals("HASH004", MessageArrays.messageHashes.get(index));
        assertTrue(MessageArrays.sentMessages.get(index).contains("It is dinner time !"));
    }

    // 4. SEARCH ALL MESSAGES FOR RECIPIENT (+27838884567)
    @Test
    public void testSearchByRecipient() {
        loadTestData();

        int count = 0;

        for (String m : MessageArrays.storedMessages)
            if (m.contains("+27838884567")) count++;

        assertEquals(2, count); // Message 2 and Message 5
    }

    // 5. DELETE A MESSAGE USING MESSAGE HASH
    @Test
    public void testDeleteMessageByHash() {
        loadTestData();

        int before = MessageArrays.sentMessages.size();

        msg.deleteMessageByHash("HASH001");

        int after = MessageArrays.sentMessages.size();

        assertEquals(before - 1, after);
        assertFalse(MessageArrays.messageHashes.contains("HASH001"));
    }

    // 6. DISPLAY REPORT - BASIC TEST
    @Test
    public void testReportContainsSentMessages() {
        loadTestData();

        assertEquals(2, MessageArrays.sentMessages.size());
        assertEquals(2, MessageArrays.messageIDs.size());
        assertEquals(2, MessageArrays.messageHashes.size());
    }
}
    
   
