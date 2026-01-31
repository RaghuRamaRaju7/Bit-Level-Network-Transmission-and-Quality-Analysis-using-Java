
import sender.BitSender;
import receiver.BitReceiver;
import oslayer.OSBuffer;
import analysis.QualityAnalyzer;

public class Main {

    static long startTime;

    public static void main(String[] args) {

        String data = "HELLO";
        int bitsToSend = data.length() * 8;

        new Thread(() -> {
            int received = BitReceiver.receiveBits();
            long endTime = System.currentTimeMillis();
            QualityAnalyzer.analyze(bitsToSend, received, endTime - startTime);
        }).start();

        OSBuffer.bufferDelay();

        startTime = System.currentTimeMillis();
        BitSender.sendBits(data);
    }
}
