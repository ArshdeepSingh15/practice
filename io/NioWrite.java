import java.io.IOException;

import java.nio.file.Files;

import java.nio.file.Paths;

import java.util.Arrays;
 
public class NioWrite {

    public static void main(String[] args) {

        try {

            Files.write(Paths.get("nio_output.txt"), Arrays.asList("Line 1", "Line 2", "Line 3"));

            System.out.println("Written using NIO.");

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}
