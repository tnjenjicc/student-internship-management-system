package org.unibl.etf.ip.faculty.servlet;

import java.io.IOException;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServlet;

import org.unibl.etf.ip.faculty.model.Company;
import org.unibl.etf.ip.faculty.service.CompanyService;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;



/**
 * Servlet implementation class CompaniesServlet
 */
//@WebServlet("/companies")
public class CompanyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private final CompanyService companyService = new CompanyService();
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CompanyServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String token = (String) req.getSession().getAttribute("token");
        String action = req.getParameter("action");

        try {
            if ("edit".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Company company = companyService.getById(id, token);
                req.setAttribute("company", company);
                req.setAttribute("editMode", true);
                List<Company> companies = companyService.getAll(token);
                req.setAttribute("companies", companies);
                req.getRequestDispatcher("/WEB-INF/jsp/companiesList.jsp").forward(req, resp);
                return;
            }

            if ("toggle".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                boolean active = Boolean.parseBoolean(req.getParameter("active"));
                companyService.toggleActive(id, active, token);
                resp.sendRedirect(req.getContextPath() + "/companies?success=Status+kompanije+promijenjen.");
                return;
            }

            List<Company> companies = companyService.getAll(token);
            String search = req.getParameter("search");
            if (search != null && !search.isBlank()) {
                String low = search.toLowerCase();
                companies = companies.stream()
                        .filter(c -> c.getName().toLowerCase().contains(low) || (c.getAddress() != null && c.getAddress().toLowerCase().contains(low)))
                        .toList();
                req.setAttribute("search", search);
            }

            //pagination
            int page = parsePage(req.getParameter("page"));
            int pageSize = 5;
            int total = companies.size();
            int totalPages = (int) Math.ceil((double) total / pageSize);
            int from = (page - 1) * pageSize;
            int to = Math.min(from + pageSize, total);
            req.setAttribute("companies", companies.subList(from, to));
            req.setAttribute("page", page);
            req.setAttribute("totalPages", totalPages);
            req.setAttribute("total", total);

            req.setAttribute("successMsg", req.getParameter("success"));
            req.getRequestDispatcher("/WEB-INF/jsp/companiesList.jsp").forward(req, resp);

        } catch (Exception e) {
            req.setAttribute("errorMsg", "Greska: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/companiesList.jsp").forward(req, resp);
        }
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String token = (String) req.getSession().getAttribute("token");
        String action = req.getParameter("action");

        try {
            if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                companyService.toggleActive(id, false, token);
                resp.sendRedirect(req.getContextPath() + "/companies?success=Kompanija+deaktivirana.");
                return;
            }

            String name        = req.getParameter("name");
            String description = req.getParameter("description");
            String webSite     = req.getParameter("webSite");
            String address     = req.getParameter("address");
            String username    = req.getParameter("username");
            String password    = req.getParameter("password");

            //validacija
            if (name == null || name.isBlank()) {
                req.setAttribute("errorMsg", "Naziv kompanije je obavezan.");
                doGet(req, resp); return;
            }

            Map<String, Object> data = new HashMap<>();
            data.put("name", name.trim());
            data.put("description", description);
            data.put("webSite", webSite);
            data.put("address", address);
            

            String idParam = req.getParameter("id");
            if (idParam != null && !idParam.isBlank()) {
                //update
                int id = Integer.parseInt(idParam);
                companyService.update(id, data, token);
                resp.sendRedirect(req.getContextPath() + "/companies?success=Kompanija+uspje%C5%A1no+izmijenjena.");
            } else {
                //create
                if (username == null || username.isBlank() || password == null || password.isBlank()) {
                    req.setAttribute("errorMsg", "Korisničko ime i lozinka su obavezni za novu kompaniju.");
                    doGet(req, resp); return;
                }
                
               // String hashedPassword = hashPassword(password);
                
                data.put("username", username.trim());
                data.put("password", password);
                companyService.create(data, token);
                resp.sendRedirect(req.getContextPath() + "/companies?success=Kompanija+uspje%C5%A1no+dodana.");
            }

        } catch (Exception e) {
            req.setAttribute("errorMsg", "Greška pri čuvanju: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/companiesList.jsp").forward(req, resp);
        }
    }

    private int parsePage(String p) {
        try { 
        	int v = Integer.parseInt(p); 
        	return v < 1 ? 1 : v; 
        } catch (Exception e) { 
        	return 1; 
        }
    }
    
    /*private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Greška pri sifrovanju lozinke", e);
        }
    }*/
}
