
import java.io.FileOutputStream;
import java.io.IOException;

public class m5q1 {
    public static void main(String[] args) {
        try {
            FileOutputStream fout = new FileOutputStream("myfile.txt");

            String data = "Hello Java! This is my first text file.";

            byte[] b = data.getBytes();

            fout.write(b);

            fout.close();

            System.out.println("Data written successfully.");

        } catch (IOException e) {
            System.out.println("An error occurred: " + e);
        }
    }
}
