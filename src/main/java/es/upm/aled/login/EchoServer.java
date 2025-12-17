package es.upm.aled.login;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class EchoServer {
	public static void main(String[] args) throws IOException {
	ServerSocket servidor = new ServerSocket(10007);
	Socket cliente = servidor.accept();
	InputStream in = cliente.getInputStream();
	OutputStream out = cliente.getOutputStream();
	byte[] bytes = new byte[4096];
	while(in.read(bytes) > 0) {
		out.write(bytes);
	}
	cliente.close();
	servidor.close();
	in.close();
	out.close();
	}
}
