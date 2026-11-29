import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class CalculatorTCPClient {
	public static void main(String[] args) {
		
		String host = "localhost";
		int port = 9090;
		
		try(Socket socket = new Socket(host,port);
				BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
				PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
				Scanner scanner = new Scanner(System.in)) {
			String expression ;
			while (true) {
				System.out.print("Enter expression (num op num) or 'exit' to quit:");
				expression = scanner.nextLine();
				
				out.println(expression);
				if(expression.equals("exit")) {
					System.out.println("Client closed.");
					break;
				}
				String result = in.readLine();
				if (result == null) {break;}
				
				System.out.println(expression + " = " + result);
			}
		}catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
