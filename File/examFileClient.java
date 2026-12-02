
import java.io.*;
import java.net.*;
import java.util.*;

public class examFileClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Socket s = new Socket("localhost", 6000);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        System.out.print("Enter file name: ");
        String fileName = sc.nextLine();

        out.println(fileName);

        String line;
        while ((line = in.readLine()) != null) {
            System.out.println(line);
        }

        s.close();
        sc.close();
    }
}
