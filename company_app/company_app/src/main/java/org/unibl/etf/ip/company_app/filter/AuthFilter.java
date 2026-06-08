package org.unibl.etf.ip.company_app.filter;

import java.io.IOException;
import java.util.Set;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AuthFilter implements Filter{

	private static final Set<String> PUBLIC_PATH = Set.of("/login", "/styles", "/js");

	public AuthFilter() {
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
	    HttpServletRequest req = (HttpServletRequest) request;
	    HttpServletResponse res = (HttpServletResponse) response;

	    String path = req.getRequestURI().substring(req.getContextPath().length());


	    if (path.equals("/login") || path.startsWith("/login;") || path.startsWith("/styles") || path.startsWith("/js")) {
	        chain.doFilter(request, response);
	        return;
	    }

	    HttpSession session = req.getSession(false);
	    boolean loggedIn = session != null && session.getAttribute("token") != null;

	    if (!loggedIn) {
	        res.sendRedirect(req.getContextPath() + "/login");
	        return;
	    }

	    chain.doFilter(request, response);
	}

}