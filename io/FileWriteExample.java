import java.io.BufferedWriter;

import java.io.FileWriter;

import java.io.IOException;
 
public class FileWriteExample {

    public static void main(String[] args) {

        String filename = "output.txt";
 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {

            writer.write("Hello, World!");

            writer.newLine();

            writer.write("Writing to file in Java.");

            System.out.println("Data written successfully.");

        } catch (IOException e) {

            e.printStackTrace();

        }

    }
}