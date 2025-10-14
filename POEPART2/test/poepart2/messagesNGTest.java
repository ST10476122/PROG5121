/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package poepart2;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_Lab
 */
public class messagesNGTest {
    
    public messagesNGTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
    }

    /**
     * Test of checkuserName method, of class messages.
     */
    @Test
    public void testCheckuserName() {
        System.out.println("checkuserName");
        String userName = "";
        messages instance = new messages();
        boolean expResult = false;
        boolean result = instance.checkuserName(userName);
        assertEquals(result, expResult);
    }

    /**
     * Test of checkpasswordComplexity method, of class messages.
     */
    @Test
    public void testCheckpasswordComplexity() {
        System.out.println("checkpasswordComplexity");
        String Password = "";
        messages instance = new messages();
        boolean expResult = false;
        boolean result = instance.checkpasswordComplexity(Password);
        assertEquals(result, expResult);
    }

    /**
     * Test of checkcellPhoneNumber method, of class messages.
     */
    @Test
    public void testCheckcellPhoneNumber() {
        System.out.println("checkcellPhoneNumber");
        String number = "";
        messages instance = new messages();
        boolean expResult = false;
        boolean result = instance.checkcellPhoneNumber(number);
        assertEquals(result, expResult);
        
    }

    /**
     * Test of message method, of class messages.
     */
    @Test
    public void testMessage() {
        System.out.println("message");
        messages instance = new messages();
        String expResult = "";
        String result = instance.message();
        assertEquals(result, expResult);
        
    }

    
    @Test
    public void testSendmessage() {
        System.out.println("sendmessage");
        messages instance = new messages();
        String expResult = "";
        String result = instance.sendmessage();
        assertEquals(result, expResult);
        
    }

    /**
     * Test of checkMessageId method, of class messages.
     */
    @Test
    public void testCheckMessageId() {
        System.out.println("checkMessageId");
        messages instance = new messages();
        String expResult = "";
        String result = instance.checkMessageId();
        assertEquals(result, expResult);
        
    }

    /**
     * Test of storeMessage method, of class messages.
     */
    @Test
    public void testStoreMessage() {
        System.out.println("storeMessage");
        messages instance = new messages();
        String expResult = "";
        String result = instance.storeMessage();
        assertEquals(result, expResult);
        
    }

    /**
     * Test of disregardMessage method, of class messages.
     */
    @Test
    public void testDisregardMessage() {
        System.out.println("disregardMessage");
        messages instance = new messages();
        String expResult = "";
        String result = instance.disregardMessage();
        assertEquals(result, expResult); 
    }

    /**
     * Test of returnTotalMessages method, of class messages.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        messages instance = new messages();
        int expResult = 0;
        int result = instance.returnTotalMessages();
        assertEquals(result, expResult);
    }

    /**
     * Test of generateUniqueID method, of class messages.
     */
    @Test
    public void testGenerateUniqueID() {
        System.out.println("generateUniqueID");
        messages instance = new messages();
        String expResult = "";
        String result = instance.generateUniqueID();
        assertEquals(result, expResult);
    }

    /**
     * Test of createMessageHash method, of class messages.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String messageID = "";
        int messageNum = 0;
        String msg = "";
        messages instance = new messages();
        String expResult = "";
        String result = instance.createMessageHash(messageID, messageNum, msg);
        assertEquals(result, expResult);
    }

    /**
     * Test of printmessages method, of class messages.
     */
    @Test
    public void testPrintmessages() {
        System.out.println("printmessages");
        messages instance = new messages();
        String expResult = "";
        String result = instance.printmessages();
        assertEquals(result, expResult);
    }
    
}
