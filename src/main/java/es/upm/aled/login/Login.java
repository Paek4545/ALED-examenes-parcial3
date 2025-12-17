package es.upm.aled.login;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Servlet implementation class Login
 */
@WebServlet("/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("/login.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		String pagina="", linea;
		while((linea = html.readLine()) != null) {
			pagina += linea;
		}
		PrintWriter out = response.getWriter();
		response.setContentType(pagina);
		out.println(pagina);
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("/login.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		String pagina="", linea;
		while((linea = html.readLine()) != null) {
			pagina += linea;
		}
		PrintWriter out = response.getWriter();
		response.setContentType(pagina);
		
		String usuario = request.getParameter("usuario");
		String contraseña = request.getParameter("contraseña");
		HttpSession sesion = request.getSession();
		String login = (String) sesion.getAttribute(usuario);
		
		if(usuario == null || contraseña == null || !contraseña.equals(login)) {
			pagina = pagina.replace("<h2></h2>", "<h2>INCORRECTO</h2>");
		} else {
			pagina = pagina.replace("<h2></h2>", "<h2>CORRECTO</h2>");
		}
		out.println(pagina);
		out.close();
		
		
	}

}
