
import java.net.*;
import java.util.Date;

public class examTimeServer {
    public static void main(String args[]) throws Exception {

        DatagramSocket socket = new DatagramSocket(9876);

        byte[] receiveData = new byte[1024];

        System.out.println("Server Started...");

        while (true) {

            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);

            socket.receive(receivePacket);

            System.out.println("Request received.");

            String time = new Date().toString();

            byte[] sendData = time.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length,
                    receivePacket.getAddress(),
                    receivePacket.getPort());

            socket.send(sendPacket);

            System.out.println("Time Sent.");
        }
    }
}
