import java.io.IOException;

import java.nio.file.Files;

import java.nio.file.Paths;

import java.util.List;
 
public class NioRead {

    public static void main(String[] args) {

        try {

            List<String> lines = Files.readAllLines(Paths.get("nio_output.txt"));

            for (String line : lines) {

                System.out.println("Read: " + line);

            }

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}
