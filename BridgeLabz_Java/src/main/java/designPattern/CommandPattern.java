package designPattern;

import java.util.ArrayDeque;
import java.util.Deque;

/*
 * 14. Command Pattern
 *
 * Wrap a request as an object, so it can be passed around, queued or undone.
 *  1. Create Command interface.
 *  2. Create Light class (receiver).
 *  3. Create LightOnCommand and LightOffCommand.
 *  4. Create RemoteControl class.
 *  5. Execute commands.
 */
public class CommandPattern {

    // Every action is an object with execute and undo
    interface Command {
        void execute();
        void undo();
    }

    // Receiver: the object that actually does the work
    static class Light {
        private final String roomName;

        Light(String roomName) {
            this.roomName = roomName;
        }

        void turnOn() {
            System.out.println(roomName + " light is ON");
        }

        void turnOff() {
            System.out.println(roomName + " light is OFF");
        }
    }

    static class LightOnCommand implements Command {
        private final Light targetLight;

        LightOnCommand(Light targetLight) {
            this.targetLight = targetLight;
        }

        @Override
        public void execute() {
            targetLight.turnOn();
        }

        // Undoing "on" means turning it off
        @Override
        public void undo() {
            targetLight.turnOff();
        }
    }

    static class LightOffCommand implements Command {
        private final Light targetLight;

        LightOffCommand(Light targetLight) {
            this.targetLight = targetLight;
        }

        @Override
        public void execute() {
            targetLight.turnOff();
        }

        // Undoing "off" means turning it on
        @Override
        public void undo() {
            targetLight.turnOn();
        }
    }

    // Invoker: runs commands without knowing what they do inside
    static class RemoteControl {
        // Executed commands, newest on top, so they can be undone in reverse
        private final Deque<Command> commandHistory = new ArrayDeque<>();

        void pressButton(Command command) {
            command.execute();
            commandHistory.push(command);
        }

        void pressUndo() {
            if (commandHistory.isEmpty()) {
                System.out.println("Nothing to undo");
                return;
            }
            System.out.print("Undo -> ");
            commandHistory.pop().undo();
        }
    }

    public static void main(String[] args) {
        Light livingRoomLight = new Light("Living room");
        Light kitchenLight = new Light("Kitchen");
        RemoteControl remoteControl = new RemoteControl();

        // The remote only sees Command objects
        remoteControl.pressButton(new LightOnCommand(livingRoomLight));
        remoteControl.pressButton(new LightOnCommand(kitchenLight));
        remoteControl.pressButton(new LightOffCommand(livingRoomLight));

        // Undo everything, newest first
        remoteControl.pressUndo();
        remoteControl.pressUndo();
        remoteControl.pressUndo();
        remoteControl.pressUndo();
    }
}