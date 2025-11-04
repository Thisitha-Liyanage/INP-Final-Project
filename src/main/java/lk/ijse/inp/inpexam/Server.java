package lk.ijse.inp.inpexam;

import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    private static final List<DataOutputStream> clientOutputs = Collections.synchronizedList(new ArrayList<>());
    private static DataInputStream inStream;
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server started...");

            while (true) {
                Socket socket = serverSocket.accept();
                inStream = new DataInputStream(socket.getInputStream());
                String connectMsg = inStream.readUTF();
                System.out.println(connectMsg);

                DataOutputStream outStream = new DataOutputStream(socket.getOutputStream());
                clientOutputs.add(outStream);

                new Thread(() -> {
                        clientHandler(socket);
                }).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void clientHandler(Socket socket){
        try {
            inStream = new DataInputStream(socket.getInputStream());
            String msg = null;

            while (true) {
                try {
                    msg = inStream.readUTF();
                    System.out.println(msg);

                    synchronized (clientOutputs) {
                        for (DataOutputStream dos : clientOutputs) {
                            dos.writeUTF(msg);
                            dos.flush();
                        }
                    }
                } catch (IOException e) {
                    inStream = new DataInputStream(socket.getInputStream());
                    try{
                        msg = inStream.readUTF();
                        System.out.println(msg);
                    }catch (SocketException se){
                        System.out.println("User Close Connection");
                    }catch (EOFException eof){
                        System.out.println("User Close Connection");
                    }
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
