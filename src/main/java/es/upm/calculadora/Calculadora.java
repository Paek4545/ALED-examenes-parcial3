package es.upm.calculadora;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Servlet implementation class Calculadora
 */
@WebServlet("/calculadora")
public class Calculadora extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Calculadora() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("/calculadora.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		String pagina="", linea;
		while((linea = html.readLine()) != null) {
		pagina += linea;	
		}
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("/calculadora.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		String pagina="", linea;
		while((linea = html.readLine()) != null) {
		pagina += linea;	
		}
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		Integer n1 = Integer.parseInt(request.getParameter("n1"));
		Integer n2 = Integer.parseInt(request.getParameter("n2"));
		String operacion = request.getParameter("operacion");
		
		int resultado = 0;
		if(operacion.equals("suma")) {
			resultado = n1 + n2;
		} else if (operacion.equals("resta")) {
			resultado = n1 - n2;
		}
		pagina = pagina.replace("<h2></h2>", "<h2>El resultado es : " + resultado + "</h2>");
		out.println(pagina);
		out.close();
	}

}
