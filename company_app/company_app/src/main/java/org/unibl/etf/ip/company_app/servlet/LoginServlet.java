package org.unibl.etf.ip.company_app.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.unibl.etf.ip.company_app.model.LoginResponse;
import org.unibl.etf.ip.company_app.service.AuthService;


/**
 * Servlet implementation class LoginServlet
 */
//@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private final AuthService authService = new AuthService();
    
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		
		if(session != null && session.getAttribute("token") != null) {
			response.sendRedirect(request.getContextPath() + "/jsp/internshipsList.jsp");
			return;
		}
		
		request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		//validacija
		if(username == null || username.isBlank() || password == null || password.isBlank()) {
			request.setAttribute("error", "Korisničko ime i lozinka su obavezni.");
			request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
            return;
		}
		
		try {
            LoginResponse login = authService.login(username.trim(), password);
            
            if (login == null) {
                request.setAttribute("error", "Pogrešno korisničko ime ili lozinka.");
                request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
                return;
            }

            if (!"COMPANY".equals(login.getRole())) {
            	request.setAttribute("error", "Pristup dozvoljen samo korisnicima kompanija.");
                request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
                return;
            }

            HttpSession session = request.getSession(true);
            session.setAttribute("token", login.getToken());
            session.setAttribute("username", login.getUsername());
            session.setAttribute("role", login.getRole());
            session.setAttribute("userId", login.getUserId());
            session.setAttribute("companyId", login.getProfileId());

            response.sendRedirect(request.getContextPath() + "/jsp/internshipsList.jsp");

        } catch (IOException e) {
        	request.setAttribute("error", "Pogrešno korisničko ime ili lozinka.");
        	request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
        }
	}

}
