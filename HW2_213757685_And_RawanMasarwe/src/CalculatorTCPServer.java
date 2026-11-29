import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class CalculatorTCPServer {
	public static void main(String[] args) {
		int port = 9090;

		try (ServerSocket serverSocket = new ServerSocket(port)) {
			System.out.println("Server is listening on port " + port + "...");

			while (true) {
				try (Socket clientSocket = serverSocket.accept();
						BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
						PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
					System.out.println("Client connected");
					Double ans = null;

					String line;
					while ((line = in.readLine()) != null) {
						System.out.println("Received expression: " + line);

						if (line.equals("exit")) {
							System.out.println("Client requested to close connection.");
							break;
						}

						String[] parts = line.split(" ", -1);
						if (parts.length != 3) {
							out.println("Error: Invalid expression");
							continue;
						}

						if ((parts[0].equals("ANS") || parts[2].equals("ANS")) && ans == null) {
							out.println("Error: No previous result");
							continue;
						}

						double num1, num2;
						try {
							if (parts[0].equals("ANS")) {
								num1 = ans;
							} else {
								num1 = Double.parseDouble(parts[0]);
							}

							if (parts[2].equals("ANS")) {
								num2 = ans;
							} else {
								num2 = Double.parseDouble(parts[2]);
							}
						} catch (NumberFormatException e) {
							out.println("Error: Invalid expression");
							continue;
						}

						String op = parts[1];
						double result;

						if (op.equals("+")) {
							result = num1 + num2;
						} else if (op.equals("-")) {
							result = num1 - num2;
						} else if (op.equals("*")) {
							result = num1 * num2;
						} else if (op.equals("/")) {
							if (num2 == 0) {
								out.println("Error: Division by zero");
								continue;
							}
							result = num1 / num2;
						} else {
							out.println("Error: Invalid expression");
							continue;
						}

						ans = result;
						out.println(Double.toString(result));
					}

					System.out.println("Client disconnected.");
				} catch (IOException e) {
					System.out.println(e.getMessage());
				}
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}