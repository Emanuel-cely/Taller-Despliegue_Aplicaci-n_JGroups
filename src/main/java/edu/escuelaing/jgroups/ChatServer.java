package edu.escuelaing.jgroups;

import static spark.Spark.*;
import com.google.gson.Gson;
import org.jgroups.*;
import org.jgroups.util.Util;

import java.io.*;
import java.util.*;

public class ChatServer implements Receiver {
    private static final List<String> messages = Collections.synchronizedList(new ArrayList<>());
    private JChannel channel;
    private final Gson gson = new Gson();

    public static void main(String[] args) throws Exception {
        new ChatServer().start();
    }

    public void start() throws Exception {
        channel = new JChannel().setReceiver(this);
        channel.connect("ChatCluster");

        port(4567);
        ipAddress("0.0.0.0");
        staticFiles.location("/public");

        System.out.println("Servidor web iniciado en http://localhost:4567");

        post("/send", (req, res) -> {
            Map<String, String> data = gson.fromJson(req.body(), Map.class);
            String username = data.get("username");
            String text = data.get("text");

            String msgText = username + ": " + text;
            Message msg = new ObjectMessage(null, msgText);
            channel.send(msg);

            return "OK";
        });

        get("/messages", (req, res) -> {
            res.type("application/json");
            synchronized (messages) {
                return gson.toJson(messages);
            }
        });
    }

    @Override
    public void receive(Message msg) {
        String line = msg.getObject().toString();
        System.out.println(line);
        messages.add(line);
    }

    @Override
    public void viewAccepted(View view) {
        System.out.println("** view: " + view);
    }

    @Override
    public void getState(OutputStream output) throws Exception {
        synchronized (messages) {
            Util.objectToStream(messages, new DataOutputStream(output));
        }
    }

    @Override
    public void setState(InputStream input) throws Exception {
        List<String> list = (List<String>) Util.objectFromStream(new DataInputStream(input));
        synchronized (messages) {
            messages.clear();
            messages.addAll(list);
        }
    }
}
