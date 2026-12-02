
import java.net.*;
import java.util.Scanner;

public class examTimeClient {
    public static void main(String args[]) throws Exception {

        Scanner sc = new Scanner(System.in);

        DatagramSocket socket = new DatagramSocket();

        System.out.print("Enter server IP address: ");
        String serverIP = sc.nextLine();

        System.out.print("Enter server port number: ");
        int port = sc.nextInt();

        InetAddress ip = InetAddress.getByName(serverIP);

        byte[] sendData = new byte[0];

        DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, ip, port);

        socket.send(sendPacket);

        byte[] receiveData = new byte[1024];

        DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);

        socket.receive(receivePacket);

        String time = new String(receivePacket.getData(), 0, receivePacket.getLength());

        System.out.println("\nTime received from server:");
        System.out.println(time);

        socket.close();

        sc.close();
    }
}

