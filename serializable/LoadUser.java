import java.io.FileInputStream;

import java.io.ObjectInputStream;
 
public class LoadUser {

    public static void main(String[] args) {

        try {

            ObjectInputStream in = new ObjectInputStream(new FileInputStream("user.ser"));

            User user = (User) in.readObject();

            in.close();
 
            user.printInfo();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}

 