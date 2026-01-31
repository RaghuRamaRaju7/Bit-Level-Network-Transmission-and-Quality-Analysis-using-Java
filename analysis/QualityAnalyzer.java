
package analysis;

public class QualityAnalyzer {

    public static void analyze(int sentBits, int receivedBits, long timeMs) {
        double lossRate = ((double)(sentBits - receivedBits) / sentBits) * 100;
        double throughput = (sentBits * 1000.0) / timeMs;

        System.out.println("\n=== Network Quality Report ===");
        System.out.println("Bits Sent        : " + sentBits);
        System.out.println("Bits Received    : " + receivedBits);
        System.out.println("Bit Loss Rate    : " + lossRate + " %");
        System.out.println("Throughput       : " + throughput + " bits/sec");
        System.out.println("Transmission Time: " + timeMs + " ms");
    }
}
