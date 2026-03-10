import java.io.FileOutputStream;

import java.io.ObjectOutputStream;
 
public class SaveUser {

    public static void main(String[] args) {

        User user = new User("rishabh", "qwerty@123");
 
        try {

            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("user.ser"));

            out.writeObject(user);

            out.close();

            System.out.println("User object serialized.");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}