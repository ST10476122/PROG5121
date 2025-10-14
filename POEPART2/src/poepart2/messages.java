/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poepart2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import javax.swing.JOptionPane;


/**
 *
 * @author RC_Student_Lab
 */
public class messages {
    public String username;
    public String password;
    public String recipientNumber;
    boolean allValid = true;
    
        ArrayList <String> disregardMessage = new ArrayList<String>();
        ArrayList <String> storeMessage = new ArrayList<String>();
        ArrayList <String> sendMessage = new ArrayList<String>();
        ArrayList <String> hashID = new ArrayList<String>();
        ArrayList <String> recipientPhone = new ArrayList<String>();
        ArrayList <String> uniqueID = new ArrayList<String>();
        Random random = new Random();
        
    public boolean checkuserName(String userName){
        return (username.matches("^(?=.*[a-z])(?=.*[0-9])(?=.*[_]).{5}$"));  
    }
    public boolean checkpasswordComplexity(String Password) { 
       return (password.matches("^(?=.*[a-z])(?=.*[0-9])(?=.*[A-Z])(?=.*[@!#$%&_-]).{8,}$"));    
    }
    public boolean checkcellPhoneNumber(String number) {
        return (recipientNumber.matches("^\\+27(?=.*[6-8])(?=.*[0-9]).{9}$"));
    } 
 
    public String message () {
        
        JOptionPane.showMessageDialog(null,"This is the Messages section", "Messages", JOptionPane.INFORMATION_MESSAGE);
        
        do {
        this.username = JOptionPane.showInputDialog(null, "Please enter your username you are registered with " + "\n"
             + "-Please ensure you have complied with requirement of 5 characters in length " +"\n" 
             + "-Please ensure that you have an underscore", "Entering", JOptionPane.INFORMATION_MESSAGE);
        if(!checkuserName(this.username)){
            JOptionPane.showMessageDialog(null, "Username is not correctly formatted," + "\n" 
                + "-Please ensure that your username contains an underscore " + "\n" 
                + "-Please ensure that your username is no longer than five charactes in length", "Failure", JOptionPane.ERROR_MESSAGE); 
            
        }else{ 
            JOptionPane.showMessageDialog(null, "Username successfully verified","Verified", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkuserName(this.username));
        

        do { 
        this.password = JOptionPane.showInputDialog(null,"Please enter your password which you have registered with", "Requested", JOptionPane.INFORMATION_MESSAGE);
        if(!checkpasswordComplexity(this.password)){
            JOptionPane.showMessageDialog(null,"Password is not correctly formatted, " + "\n"
                    + "-Please ensure that you password containes at least eight characters, " + "\n"
                    + "-Please ensure that you have a capital letter, " + "\n"
                    + "-Plese ensure your password a number " + "\n"
                    + "-Plese ensure your passworda speacial character" , " Defect ", JOptionPane.ERROR_MESSAGE);
        }else{
            JOptionPane.showMessageDialog(null,"Password is successfully approved","Accepted", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkpasswordComplexity(this.password));
        
        if(!checkuserName(username) && !checkpasswordComplexity(password)){
            JOptionPane.showMessageDialog(null,"You need to be registered if you want to send any messages", "Vaildate", JOptionPane.PLAIN_MESSAGE);
            return "Welcome";
        }    
        
        if (username.equals(username) && password.equals(password)) {
            JOptionPane.showMessageDialog(null, "Welcome to the QuickChatBot", "Message", JOptionPane.PLAIN_MESSAGE);
        }else {
            JOptionPane.showMessageDialog(null, "You have entered incorrect credintials", "Defected", JOptionPane.ERROR_MESSAGE);
        }
        
        String[] options = {"Send Messages", "Show Recently sent message", "Exit"};
        int choices =JOptionPane.showOptionDialog(null, "Welcome to chatbot", "Introduction", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[2]);
        
        switch (choices){
            case 0 -> sendmessage();
            case 1 -> JOptionPane.showMessageDialog(null,"Coming soon");
            case 2 -> System.exit(0);
        }
        return "Welcome";
      }
    public String sendmessage() { // start of method
        
        do{
            this.recipientNumber = JOptionPane.showInputDialog(null, "Enter recipient number beginning with the international code of +27", "Recipient Number", JOptionPane.PLAIN_MESSAGE);
            if(!checkcellPhoneNumber(this.recipientNumber)) {
                JOptionPane.showMessageDialog(null, "Invaild recipient number", "Denied", JOptionPane.ERROR_MESSAGE);
                allValid = false;
            }else {
                JOptionPane.showMessageDialog(null, "Recipient Number has been captured", "Captured",JOptionPane.INFORMATION_MESSAGE);
            }
        } while (!checkcellPhoneNumber(this.recipientNumber));
        
        String messageNumber = JOptionPane.showInputDialog(null, "How many messages would you want to send", "Proceed", JOptionPane.QUESTION_MESSAGE);
        if(messageNumber == null){
            return "Messages";
        }
        
        try{
            int numMessages = Integer.parseInt(messageNumber);
            for(int i = 0; i < numMessages; i++){
               String message = JOptionPane.showInputDialog(null, String.format("Enter your message and no longer than 250 words (%d of %d): " ,i + 1, numMessages)); 
               if (message == null){
                   return " Nice ";
               }
    
            String id = checkMessageId();
            JOptionPane.showMessageDialog(null,id);
            
            String[] options = {"Send", "Store", "Disregard"};
            int action = JOptionPane.showOptionDialog(null, "What would your preference be for the next action ", "Message actions", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null,options, options[2]);
            
            
            switch(action){
                case 0 ->{
                    sendMessage.add(message);
                    if (message.length() <= 250 ){
                        JOptionPane.showMessageDialog(null, "Message Approved", "Approved",JOptionPane.INFORMATION_MESSAGE);
                    }else {
                        JOptionPane.showMessageDialog(null, "Sorry your message can not be sent as the message is over 250 characters.", "Rejection", JOptionPane.ERROR_MESSAGE);
                    }
                    int number = sendMessage.size();
                    String hash = createMessageHash(id, number, message);
                    hashID.add(hash);
                    JOptionPane.showMessageDialog(null, "Sucessfully sent Message \n Message ID :" + id + "\n Hash ID" + hash + message.toUpperCase());
                }
                case 1 ->{
                    storeMessage.add(message);
                    JOptionPane.showMessageDialog(null, "Stored Successfully", "Stored", JOptionPane.INFORMATION_MESSAGE );
                }
                case 2 ->{
                    disregardMessage.clear();
                    JOptionPane.showMessageDialog(null,"Your message has been disregared", "Disregared Message", JOptionPane.INFORMATION_MESSAGE);
                    uniqueID.add(id);
                }
                default -> {
                    return "Nice";
                }
            }
            }
           
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Invalid number of messages. Please enter a whole number.", "Error", JOptionPane.ERROR_MESSAGE);
    }
        JOptionPane.showMessageDialog(null,printmessages());
        JOptionPane.showMessageDialog(null, returnTotalMessages());
        
        int nextAction = JOptionPane.showOptionDialog(
        null,
        "What would you like to do next?",
        "Next Action",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Send Another Message", "Exit"},
        "Send Another Message"
         );

        if (nextAction == JOptionPane.NO_OPTION) {
        System.exit(0);
        }
        
            return "Done";
    }// end of method
     
    
    public String checkMessageId() {
        String id;
        
        do{
            int firstNum = 1 + random.nextInt(9);
            int remainingNum = random.nextInt(1_000_000_000);
            id = firstNum + String.format("%09d", remainingNum);
                    
        }while(uniqueID.contains(id));
        
        return id;  
    }
    
    public String storeMessage() {
        StringBuilder jsonBuilder = new StringBuilder();
        jsonBuilder.append("[\n");

        for (int i = 0; i < storeMessage.size(); i++) {
            jsonBuilder.append("  {\n");
            jsonBuilder.append("    \"messageID\": ").append(i + 1).append(",\n");
            jsonBuilder.append("    \"content\": \"").append(storeMessage.get(i).replace("\"", "\\\"")).append("\",\n");
            String recipient = (recipientPhone.size() > i) ? recipientPhone.get(i) : "N/A";
            jsonBuilder.append("    \"recipientNumber\": \"").append(recipient).append("\"\n");
            jsonBuilder.append("  }");
            if (i < storeMessage.size() - 1) jsonBuilder.append(",");
            jsonBuilder.append("\n");
        }

        jsonBuilder.append("]");

        try (FileWriter file = new FileWriter("messages.json")) {
            file.write(jsonBuilder.toString());
            file.flush();
            JOptionPane.showMessageDialog(null, "Messages saved to messages.json successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving messages: " + e.getMessage());
    }
        return "Coming soon";
    }
    
    public String disregardMessage (){
        System.exit(0);
        return " Disregarded ";
    }
    
    public int returnTotalMessages() {
        return sendMessage.size();
    }
    
    public String generateUniqueID() {
    String newID;
    
    do {
    long idValue = random.nextLong(9000000000L) + 1000000000L;
    newID = String.valueOf(idValue);
    } while (uniqueID.contains(newID));
        uniqueID.add(newID);
        return newID;
    }

    public String createMessageHash(String messageID, int messageNum, String msg) {
        String firstTwoId = messageID.length() >= 2 ? messageID.substring(0, 2) : messageID;
        String trimmedMsg = msg.trim();
        String firstWord = "";
        String lastWord = "";
        if (!trimmedMsg.isEmpty()) {
        String[] words = trimmedMsg.split("\\s+");
        firstWord = words[0];
        lastWord = words[words.length - 1];
        }
        String hash = firstTwoId + ":" + messageNum + ":" + firstWord + ":" + lastWord;
        return hash.toUpperCase();
    }

    public String printmessages() {
        StringBuilder display = new StringBuilder("\n ----SENT MESSAGES----\n");
        if(sendMessage.isEmpty()){
            JOptionPane.showMessageDialog(null, "No Message was sent", "Empty", JOptionPane.ERROR); 
            return "Fail";
        }
        int listSize = sendMessage.size();

        // Loop through all sent messages and their associated data
        for (int i = 0; i < listSize; i++) {
        display.append("\n--- MESSAGE ").append(i + 1).append(" of ").append(listSize).append(" ---\n");

        // Append Message ID (assuming uniqueID is correctly populated)
        if (uniqueID.size() > i) {
            display.append("Message ID: ").append(uniqueID.get(i)).append("\n");
        } else {
            display.append("Message ID: [N/A - Missing]\n");
        }

        // Append Recipient Info (assuming 'recipient' is the ArrayList for it)
        if (recipientPhone.size() > i) {
            display.append("Recipient: ").append(recipientPhone.get(i)).append("\n");
        } else {
            display.append("Recipient: [N/A - Missing]\n");
        }

        // Append Message Content
            display.append("Content: ").append(sendMessage.get(i)).append("\n");
        }

            // Show the full log to the user in a single JOptionPane
            JOptionPane.showMessageDialog(
            null,
            display.toString(),
            "Success: Sent Messages",
            JOptionPane.INFORMATION_MESSAGE
        );
        return " Great";

       
    }
}
    

