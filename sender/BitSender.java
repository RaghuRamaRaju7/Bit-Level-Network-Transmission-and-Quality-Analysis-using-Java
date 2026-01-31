
package sender;

import java.io.DataOutputStream;
import java.net.Socket;

public class BitSender {

    public static void sendBits(String message) {
        try {
            Socket socket = new Socket("localhost", 6000);
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            byte[] bytes = message.getBytes();
            for (byte b : bytes) {
                for (int i = 7; i >= 0; i--) {
                    int bit = (b >> i) & 1;
                    out.writeInt(bit);
                    Thread.sleep(5);
                }
            }
            out.writeInt(-1);
            socket.close();
        } catch (Exception e) {
            System.out.println("[Sender Error]");
        }
    }
}
