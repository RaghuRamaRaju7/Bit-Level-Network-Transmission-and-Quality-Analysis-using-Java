
package receiver;

import java.io.DataInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class BitReceiver {

    public static int receiveBits() {
        int receivedBits = 0;
        try {
            ServerSocket serverSocket = new ServerSocket(6000);
            Socket socket = serverSocket.accept();
            DataInputStream in = new DataInputStream(socket.getInputStream());

            int bit;
            while ((bit = in.readInt()) != -1) {
                receivedBits++;
            }
            socket.close();
            serverSocket.close();
        } catch (Exception e) {
            System.out.println("[Receiver Error]");
        }
        return receivedBits;
    }
}
