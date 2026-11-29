import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class QuoteUDPClient {
	public static void main(String[] args) {
		String host = "Localhost";
		int port = 8080;
		
		try(DatagramSocket clientSocket = new DatagramSocket();
				Scanner scanner = new Scanner(System.in)) {
			InetAddress serverAddress = InetAddress.getByName(host);
			byte[] receivebuff = new byte[1024];
			
			while(true) {
				System.out.println("Enter GET for quote or exit to quit:");
				String mess = scanner.nextLine();
				
				byte[] sendbuff = mess.getBytes();
				DatagramPacket  sendPac = new DatagramPacket(sendbuff, sendbuff.length,serverAddress,port);
				clientSocket.send(sendPac);
				
				if (mess.equals("exit")) {
					System.out.println("client finished.");
					break;
				}
				
				DatagramPacket receivePacket = new DatagramPacket(receivebuff, receivebuff.length);
				clientSocket.receive(receivePacket);
				
				String quote = new String(receivePacket.getData(),0,receivePacket.getLength());
				System.out.println("Quote received: "+ quote);
			}
		}catch (Exception e) {
			System.out.println(e.getMessage());
	    }
	}
}
