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
import org.unibl.etf.ip.faculty.model.WorkDiary;
import org.unibl.etf.ip.faculty.service.ApplicationService;
import org.unibl.etf.ip.faculty.service.FeedbackService;
import org.unibl.etf.ip.faculty.service.StudentService;
import org.unibl.etf.ip.faculty.service.WorkDiaryService;
import org.unibl.etf.ip.faculty.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;

/**
 * Servlet implementation class WorkDiaryServlet
 */
//@WebServlet("/WorkDiaryServlet")
public class WorkDiaryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private final WorkDiaryService workDiaryServicw = new WorkDiaryService();
	private final StudentService studentService = new StudentService();
	private final ApplicationService applicationServicw = new ApplicationService();
	private final FeedbackService feedbackService = new FeedbackService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public WorkDiaryServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String token = (String) request.getSession().getAttribute("token");


        try {
            
            List<Student> students = studentService.getAll(token);
            request.setAttribute("students", students);
            
            String studentIdParam = request.getParameter("studentId");
            if(studentIdParam != null && !studentIdParam.isBlank()) {
            	int studentId = Integer.parseInt(studentIdParam);
            	Student selected = studentService.getById(studentId, token);
            	List<WorkDiary> diary = workDiaryServicw.getByStudent(studentId, token);
            	request.setAttribute("selectedStudent", selected);
            	request.setAttribute("diary", diary);
            	
            	
                try {
                    List<?> apps = applicationServicw.getByStudent(studentId, token);
                   
                    request.setAttribute("applications", apps);
                } catch (Exception ignored) {}
            }

            request.setAttribute("successMsg", request.getParameter("success"));
            request.getRequestDispatcher("/WEB-INF/jsp/diaryList.jsp").forward(request, response);
            
        } catch (Exception e) {
        	request.setAttribute("errorMsg", "Greška: " + e.getMessage());
        	request.getRequestDispatcher("/WEB-INF/jsp/diaryList.jsp").forward(request, response);
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
	        String token = (String) request.getSession().getAttribute("token");
	        String action = request.getParameter("action");
	        String studentIdParam = request.getParameter("studentId");

	        try {
	        	
	        	if ("grade".equals(action)) {
	        	    int internshipId = Integer.parseInt(request.getParameter("internshipId"));
	        	    int studentId = Integer.parseInt(studentIdParam);
	        	    String grade = request.getParameter("grade");
	        	    String feedback = request.getParameter("feedback");

	        	    if (grade == null || grade.isBlank()) {
	        	        response.sendRedirect(request.getContextPath() + "/diary?studentId=" + studentIdParam + "&error=Ocjena+je+obavezna.");
	        	        return;
	        	    }


	        	    feedbackService.saveFacultyGrade(studentId, internshipId, Integer.parseInt(grade), token);

	        	    response.sendRedirect(request.getContextPath() + "/diary?studentId=" + studentIdParam + "&success=Ocjena+uspje%C5%A1no+sa%C4%8Duvana.");
	        	    return;
	        	}
	           

	        } catch (Exception e) {
	        	response.sendRedirect(request.getContextPath() + "/diary?studentId=" + studentIdParam
	                    + "&error=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
	            return;
	        }
	        
	        response.sendRedirect(request.getContextPath() + "/diary");
	}


}
