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

import org.unibl.etf.ip.faculty.model.Student;
import org.unibl.etf.ip.faculty.service.StudentService;

/**
 * Servlet implementation class StudentServlet
 */
//@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private final StudentService studentService = new StudentService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String token = (String) request.getSession().getAttribute("token");
        String action = request.getParameter("action");

        try {
            if ("edit".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                Student student = studentService.getById(id, token);
                request.setAttribute("editStudent", student);
                
            }

            if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                
                studentService.delete(id, token);
                response.sendRedirect(request.getContextPath() + "/students?success=Student+obrisan.");
                return;
            }

            List<Student> students = studentService.getAll(token);
            String search = request.getParameter("search");
            if (search != null && !search.isBlank()) {
                String low = search.toLowerCase();
                students = students.stream()
                        .filter(s -> s.getFullName().toLowerCase().contains(low)
                                || s.getEmail().toLowerCase().contains(low) 
                                || (s.getUsername() != null && s.getUsername().toLowerCase().contains(low)))
                        .toList();
                request.setAttribute("search", search);
            }

            //pagination
            int page = parsePage(request.getParameter("page"));
            int pageSize = 5;
            int total = students.size();
            int totalPages = (int) Math.ceil((double) total / pageSize);
            int from = (page - 1) * pageSize;
            int to = Math.min(from + pageSize, total);
            
            
            request.setAttribute("students", students.subList(from, to));
            request.setAttribute("page", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("total", total);

            request.setAttribute("successMsg", request.getParameter("success"));
            request.getRequestDispatcher("/WEB-INF/jsp/studentsList.jsp").forward(request, response);

        } catch (Exception e) {
        	request.setAttribute("errorMsg", "Greška: " + e.getMessage());
        	request.getRequestDispatcher("/WEB-INF/jsp/studentsList.jsp").forward(request, response);
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
	        String token = (String) request.getSession().getAttribute("token");
	        

	        try {
	            String firstName = request.getParameter("firstName");
	            String lastName = request.getParameter("lastName");
	            String birthDate = request.getParameter("birthDate");
	            String email = request.getParameter("email");
	            String phone = request.getParameter("phone");
	            String address = request.getParameter("address");
	            String username = request.getParameter("username");
	            String password = request.getParameter("password");

	            //validation
	            if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank() || email == null || email.isBlank()) {
	            	request.setAttribute("errorMsg", "Ime, prezime i email su obavezni.");
	                doGet(request, response); 
	                return;
	            }

	            Map<String, Object> data = new HashMap<>();
	            data.put("firstName", firstName.trim());
	            data.put("lastName", lastName);
	            data.put("birthDate", birthDate);
	            data.put("email", email);
	            data.put("phone", phone);
	            data.put("address", address);

	            String idParam = request.getParameter("id");
	            if (idParam != null && !idParam.isBlank()) {
	                //update
	                int id = Integer.parseInt(idParam);
	                studentService.update(id, data, token);
	                response.sendRedirect(request.getContextPath() + "/students?success=Student+uspje%C5%A1no+izmijenjen.");
	            } else {
	                //create
	                if (username == null || username.isBlank() || password == null || password.isBlank()) {
	                	request.setAttribute("errorMsg", "Korisničko ime i lozinka su obavezni za novog studenta.");
	                    doGet(request, response); return;
	                }
	                data.put("username", username.trim());
	                data.put("password", password);
	                studentService.create(data, token);
	                response.sendRedirect(request.getContextPath() + "/students?success=Student+uspje%C5%A1no+dodan.");
	            }

	        } catch (Exception e) {
	        	request.setAttribute("errorMsg", "Greška pri čuvanju: " + e.getMessage());
	            doGet(request, response);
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
