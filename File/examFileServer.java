
import java.io.*;
import java.net.*;

public class examFileServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(6000);
        System.out.println("Server Started");

        while (true) {
            Socket s = ss.accept();

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            String fileName = in.readLine();
            File file = new File(fileName);

            if (file.exists() && file.isFile()) {
                BufferedReader fr = new BufferedReader(new FileReader(file));

                String line;
                while ((line = fr.readLine()) != null) {
                    out.println(line);
                }

                fr.close();
            } else {
                out.println("File Not Found");
            }

            s.close();
        }
    }
}
