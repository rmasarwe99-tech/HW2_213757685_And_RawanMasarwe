import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

public class QuoteUDPServer {
	public static void main(String[] args) {
		int port = 8080;
		
		String[] quotes = { 
				"Happiness depends upon ourselves.",
				"Success is not final, failure is not fatal: it is the courage to continue that counts.",
				"Simplicity is the soul of efficiency.",
				"First, solve the problem. Then, write the code.",
				"Do not wait to strike till the iron is hot; make it hot by striking."
		};
		Random random = new Random();
		
		try(DatagramSocket serverSocket = new DatagramSocket(port)) {
			System.out.println("UDP Quote Server listening on port " + port + "...");
			byte[] receiveBuffer = new byte[1024];
			
			while(true) {
				DatagramPacket receivePacket = new DatagramPacket(receiveBuffer,receiveBuffer.length);
				serverSocket.receive(receivePacket);
				
				String request = new String(receivePacket.getData(),0,receivePacket.getLength());
				System.out.println("Request received: "+ request);
				
				if(request.equals("exit")) {
					System.out.println("Server shutting down.");
					break;
				}
				
				String chosen = quotes[random.nextInt(quotes.length)];
				byte[] sendBuff = chosen.getBytes();
				
				InetAddress clientAddress = receivePacket.getAddress();
				int clientPort = receivePacket.getPort();
				
				DatagramPacket senPac = new DatagramPacket(sendBuff, sendBuff.length,clientAddress,clientPort);
				serverSocket.send(senPac);}
			}
			catch (Exception e) {
				System.out.println(e.getMessage());
			}
	}
}
