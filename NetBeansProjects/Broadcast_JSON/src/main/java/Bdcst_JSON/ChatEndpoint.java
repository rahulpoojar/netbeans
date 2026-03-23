/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bdcst_JSON;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import javax.websocket.EncodeException;
import javax.websocket.OnClose;
import javax.websocket.OnError;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;

/**
 *
 * @author MSIS
 */
@ServerEndpoint(
    value = "/chat",
    encoders = {ChatMessageEncoder.class},
    decoders = {ChatMessageDecoder.class}
)
public class ChatEndpoint {

    private static Set<Session> sessions =
            Collections.synchronizedSet(new HashSet<>());

    @OnOpen
    public void onOpen(Session session) {
        sessions.add(session);
        System.out.println("Client Connected: " + session.getId());
    }

    @OnMessage
    public void onMessage(ChatMessage message, Session session) throws IOException, EncodeException {

        // Business Logic (Clean & Object-Oriented)
        ChatMessage response = new ChatMessage(
                message.getUsername(),
                message.getMessage(),
                LocalDateTime.now().toString()
        );

        // Broadcast to all clients
        synchronized (sessions) {
            for (Session s : sessions) {
                s.getBasicRemote().sendObject(response);
            }
        }
    }

    @OnClose
    public void onClose(Session session) {
        sessions.remove(session);
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        throwable.printStackTrace();
    }

}
