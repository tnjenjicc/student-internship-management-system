package org.unibl.etf.ip.faculty.servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.unibl.etf.ip.faculty.model.Application;
import org.unibl.etf.ip.faculty.model.Internship;
import org.unibl.etf.ip.faculty.model.Student;
import org.unibl.etf.ip.faculty.service.ApplicationService;
import org.unibl.etf.ip.faculty.service.InternshipService;

/**
 * Servlet implementation class InternshipServlet
 */
//@WebServlet("/InternshipServlet")
public class InternshipServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private final InternshipService internshipService = new InternshipService();
	private final ApplicationService applicationService = new ApplicationService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public InternshipServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String token = (String) request.getSession().getAttribute("token");

        try {
            String search = request.getParameter("search");
            List<Internship> internships;
            if (search != null && !search.isBlank()) {
                internships = internshipService.search(search, token);
                request.setAttribute("search", search);
            } else {
            	internships = internshipService.getAll(token);
            }
            
            
            //details view with applications
            String internshipIdParam = request.getParameter("internshipId");
            if(internshipIdParam != null && !internshipIdParam.isBlank()) {
            	int internshipId = Integer.parseInt(internshipIdParam);
            	Internship selected = internshipService.getById(internshipId, token);
            	List<Application> applications = applicationService.getByInternship(internshipId, token);
            	request.setAttribute("selectedInternship", selected);
            	request.setAttribute("applications", applications);
            }

            //pagination
            int page = parsePage(request.getParameter("page"));
            int pageSize = 5;
            int total = internships.size();
            int totalPages = (int) Math.ceil((double) total / pageSize);
            int from = (page - 1) * pageSize;
            int to = Math.min(from + pageSize, total);
            request.setAttribute("internships", internships.subList(from, to));
            request.setAttribute("page", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("total", total);

            request.setAttribute("successMsg", request.getParameter("success"));
            request.getRequestDispatcher("/WEB-INF/jsp/internshipsList.jsp").forward(request, response);

        } catch (Exception e) {
        	request.setAttribute("errorMsg", "Greška: " + e.getMessage());
        	request.getRequestDispatcher("/WEB-INF/jsp/internshipsList.jsp").forward(request, response);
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

}
