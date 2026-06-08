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
import org.unibl.etf.ip.faculty.model.Student;
import org.unibl.etf.ip.faculty.model.WorkDiary;
import org.unibl.etf.ip.faculty.service.ApplicationService;
import org.unibl.etf.ip.faculty.service.CVService;
import org.unibl.etf.ip.faculty.service.StudentService;
import org.unibl.etf.ip.faculty.service.WorkDiaryService;
import org.unibl.etf.ip.faculty.util.ApiClient;

/**
 * Servlet implementation class StudentDetailServlet
 */
//@WebServlet("/StudentDetailServlet")
public class StudentDetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private final StudentService studentService = new StudentService();
	private final ApplicationService applicationService = new ApplicationService();
	private final WorkDiaryService diaryService = new WorkDiaryService();
	private final CVService cvServoce = new CVService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentDetailServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        String token = (String) request.getSession().getAttribute("token");
        

        try {
            
        	int studentId = Integer.parseInt(request.getParameter("id"));
        	Student student = studentService.getById(studentId, token);
        	request.setAttribute("student", student);
        	

        	try {
        		Map<?, ?> cv = cvServoce.getStudentCV(studentId, token);
        		
        		request.setAttribute("cv", cv);
        	} catch (Exception e) {
				// TODO: handle exception
			}
        	
        	


        	
        	List<Application> aplications = applicationService.getByStudent(studentId, token);
        	request.setAttribute("applications", aplications);
        	


        	
        	List<WorkDiary> wd = diaryService.getByStudent(studentId, token);
        	request.setAttribute("diary", wd);
        	


        	
        	String internshipIdParam = request.getParameter("internshipId");
            if(internshipIdParam != null && !internshipIdParam.isBlank()) {
            	int internshipId = Integer.parseInt(internshipIdParam);
            	List<WorkDiary> filtered = diaryService.getByStudentAndInternship(studentId, internshipId, token);
            	request.setAttribute("filteredDiary", filtered);
            	request.setAttribute("selectedInternshipId", internshipId);
            }
        	
            

            request.setAttribute("successMsg", request.getParameter("success"));
            request.getRequestDispatcher("/WEB-INF/jsp/studentsDetail.jsp").forward(request, response);

        } catch (Exception e) {
        	request.setAttribute("errorMsg", "Greška: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/studentsDetail.jsp").forward(request, response);
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        String token = (String) request.getSession().getAttribute("token");
        String action = request.getParameter("action");
        int studentId = Integer.parseInt(request.getParameter("studentId"));

        try {
            if ("grade".equals(action)) {
                int applicationId = Integer.parseInt(request.getParameter("applicationId"));
                String grade = request.getParameter("grade");
                String feedback = request.getParameter("feedback");
                
                // Validacija
                if (grade == null || grade.isBlank()) {
                    response.sendRedirect(request.getContextPath() +
                            "/studentDetail?id=" + studentId + "&error=Ocjena+je+obavezna.");
                    return;
                }
                
                /*ApiClient.patch("/applications/" + applicationId + "/grade",
                        Map.of("grade", grade, "feedback", feedback != null ? feedback : ""),
                        Map.class, token);*/
                
                applicationService.saveGrade(applicationId, Integer.parseInt(grade), feedback, token);
                
                
                response.sendRedirect(request.getContextPath() + "/studentDetail?id=" + studentId + "&success=Ocjena+sa%C4%8Duvana.");
                return;
            }
        } catch (Exception e) {
        	request.setAttribute("errorMsg", "Greška: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/studentDetail?id=" + studentId);
	}


}
