/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat;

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
@ServerEndpoint("/chat")
public class ChatServer {
    
    @OnOpen
    public void onOpen(Session session) {
        System.out.println("Client Connected: " + session.getId());
    }

    @OnMessage
    public String onMessage(String message, Session session) {
        System.out.println("Received: " + message);
        return "Server Reply: " + message;
    }

    @OnClose
    public void onClose(Session session) {
        System.out.println("Connection Closed: " + session.getId());
    }
    
    @OnError
    public void onError(Session session, Throwable throwable) {
        throwable.printStackTrace();
    }
}
