package org.example;

import java.io.IOException;
import java.net.*;

public class MyEchoClient {
    private DatagramSocket socket;
    private InetAddress address;

    public final static int PORT = 9000;

    private byte[] buf;


    public MyEchoClient() throws UnknownHostException, SocketException {
        socket = new DatagramSocket();
        address = InetAddress.getByName("localhost");
    }



    public String  sendEcho(String msg) throws IOException {
        buf = msg.getBytes();
        DatagramPacket packet = new DatagramPacket(buf, buf.length, address, PORT);
        socket.send(packet);
        packet = new DatagramPacket(buf, buf.length);
        socket.receive(packet);
        String received = new String(packet.getData(), 0, packet.getLength());
        return received;
    }


    public void close() {
        socket.close();
    }




    public static void main(String[] args) {
        String[] messages = {"Hello", "What's up,", "Bro"};


        try {

            MyEchoClient myEchoClient = new MyEchoClient();

            for(String message : messages) {

                myEchoClient.sendEcho(message);
                Thread.sleep(1000);
            }

        } catch (IOException | InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}