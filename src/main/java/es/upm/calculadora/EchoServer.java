package es.upm.calculadora;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.Date;

public class EchoServer {

	public static void main(String[] args) {
		ServerSocket servidor = new ServerSocket(3002);
		Socket cliente = servidor.accept();
		OutputStream out = cliente.getOutputStream();
		PrintWriter outTxt = new PrintWriter(out);
		outTxt.println(new Date().toString());
		outTxt.close();
		cliente.close();
	}

}
