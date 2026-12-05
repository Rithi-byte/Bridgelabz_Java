package designPattern;

import java.util.ArrayList;
import java.util.List;

/*
 * 17. Mediator Pattern
 *
 * Let objects communicate through a central mediator instead of referring to
 * each other directly.
 *  1. Create ChatMediator interface.
 *  2. Create ChatRoom class.
 *  3. Create User class.
 *  4. Send messages via mediator.
 */
public class MediatorPattern {

    // Users talk only to the mediator
    interface ChatMediator {
        void addUser(User chatUser);
        void sendMessage(String message, User sender);
    }

    // Concrete mediator: delivers each message to every other user
    static class ChatRoom implements ChatMediator {
        private final List<User> chatUsers = new ArrayList<>();

        @Override
        public void addUser(User chatUser) {
            chatUsers.add(chatUser);
            System.out.println(chatUser.userName + " joined the chat");
        }

        @Override
        public void sendMessage(String message, User sender) {
            for (User chatUser : chatUsers) {
                // The sender does not receive their own message
                if (chatUser != sender) {
                    chatUser.receive(message, sender.userName);
                }
            }
        }
    }

    // A participant that knows only the mediator
    static class User {
        private final String userName;
        private final ChatMediator chatMediator;

        User(String userName, ChatMediator chatMediator) {
            this.userName = userName;
            this.chatMediator = chatMediator;
        }

        // Hands the message to the mediator for delivery
        void send(String message) {
            System.out.println("\n" + userName + " sends: " + message);
            chatMediator.sendMessage(message, this);
        }

        void receive(String message, String senderName) {
            System.out.println("  " + userName + " received from " + senderName + ": " + message);
        }
    }

    public static void main(String[] args) {
        ChatMediator projectChatRoom = new ChatRoom();

        User arun = new User("Arun", projectChatRoom);
        User bala = new User("Bala", projectChatRoom);
        User charan = new User("Charan", projectChatRoom);

        // Register users with the mediator
        projectChatRoom.addUser(arun);
        projectChatRoom.addUser(bala);
        projectChatRoom.addUser(charan);

        arun.send("Hi team, standup in 5 minutes");
        bala.send("Joining now");
    }
}