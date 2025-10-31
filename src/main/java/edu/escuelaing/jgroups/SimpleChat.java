package edu.escuelaing.jgroups;

import org.jgroups.*;
import org.jgroups.util.Util;
import java.io.*;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class SimpleChat implements Receiver{
    JChannel channel;
    String user_name = System.getProperty("user.name", "n/a");
    final List<String> state = new LinkedList<>();

    private void start() throws Exception {
        channel = new JChannel().setReceiver(this);
        channel.connect("ChatCluster");

        channel.getState(null, 10000);

        eventLoop();
        channel.close();
    }
     private void eventLoop() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine();
            if (line.equalsIgnoreCase("quit") || line.equalsIgnoreCase("exit"))
                break;

            String messageText = "[" + user_name + "] " + line;
            Message msg = new ObjectMessage(null, messageText);
            try {
                channel.send(msg);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        scanner.close();
    }

    @Override
    public void receive(Message msg) {
        String line = msg.getSrc() + ": " + msg.getObject();
        System.out.println(line);
        synchronized (state) {
            state.add(line);
        }
    }

    @Override
    public void viewAccepted(View new_view) {
        System.out.println("** view: " + new_view);
    }

    @Override
    public void getState(OutputStream output) throws Exception {
        synchronized (state) {
            Util.objectToStream(state, new DataOutputStream(output));
        }
    }

    @Override
    public void setState(InputStream input) throws Exception {
        List<String> list = (List<String>) Util.objectFromStream(new DataInputStream(input));
        synchronized (state) {
            state.clear();
            state.addAll(list);
        }
        System.out.println(list.size() + " messages in chat history:");
        list.forEach(System.out::println);
    }

    public static void main(String[] args) throws Exception {
        new SimpleChat().start();
    }
}
