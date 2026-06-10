package hust.soict.dsai.garbage;

import java.io.IOException;
import java.nio.file.*;

public class NoGarbage {
	public static void main(String[] args) throws IOException {
        String filename = "test.txt";
        byte[] inputBytes = Files.readAllBytes(Paths.get(filename));

        long startTime = System.currentTimeMillis();

        StringBuffer outputBuffer = new StringBuffer(inputBytes.length);
        for (byte b : inputBytes) {
            outputBuffer.append((char) b);
        }

        String outputString = outputBuffer.toString();

        long endTime = System.currentTimeMillis();
        System.out.println("Length: " + outputString.length());
        System.out.println("Time taken ussing StringBuffer: " + (endTime - startTime));
    }
}	